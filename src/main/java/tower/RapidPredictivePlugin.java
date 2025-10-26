package tower;

import arc.Events;
import arc.struct.ObjectMap;
import arc.struct.Seq;
import arc.util.Time;
import mindustry.Vars;
import mindustry.game.EventType;
import mindustry.gen.Building;
import mindustry.gen.Groups;
import mindustry.mod.Plugin;
import mindustry.type.Item;
import mindustry.type.Liquid;
import mindustry.world.Block;
import mindustry.world.blocks.defense.ForceProjector;
import mindustry.world.blocks.defense.OverdriveProjector;
import mindustry.world.blocks.power.ConsumeGenerator;
import mindustry.world.blocks.power.NuclearReactor;
import mindustry.world.blocks.power.PowerGenerator;
import mindustry.world.blocks.production.BeamDrill;
import mindustry.world.blocks.production.GenericCrafter;
import mindustry.world.blocks.production.Separator;

public final class RapidPredictivePlugin extends Plugin {

    /* --------------------------------------------------------------------- */
    /* Configuration                                                         */
    /* --------------------------------------------------------------------- */
    /** How many ticks to wait between refill passes. 30 ticks ≈ 0.5 seconds. */
    private static final int REFILL_INTERVAL_TICKS = 30;

    /* --------------------------------------------------------------------- */
    /* State                                                                  */
    /* --------------------------------------------------------------------- */
    private int tickCounter = 0;                        // counts game-ticks
    private final ObjectMap<Block, BlockConsumers> cache = new ObjectMap<>();

    /* --------------------------------------------------------------------- */
    /* Constructor                                                            */
    /* --------------------------------------------------------------------- */
    public RapidPredictivePlugin() {
        Events.run(EventType.Trigger.update, this::onUpdate);
    }

    /* --------------------------------------------------------------------- */
    /* Update                                                                 */
    /* --------------------------------------------------------------------- */
    private void onUpdate() {

        /* 1) Only when a sector is actually running ----------------------- */
        if (!Vars.state.isPlaying()) return;

        /* 2) Run the heavy pass every N ticks ---------------------------- */
        if (++tickCounter % REFILL_INTERVAL_TICKS != 0) return;

        /* 3) Refill blocks ------------------------------------------------ */
        Groups.build.each(b -> {
            Block block = b.block;
            if (!isHandled(block)) return;

            BlockConsumers consumers = cache.get(block);
            if (consumers == null) {
                consumers = new BlockConsumers(block);
                cache.put(block, consumers);
            }
            fill(b, consumers);
        });
    }

    /* --------------------------------------------------------------------- */
    /* Core logic                                                             */
    /* --------------------------------------------------------------------- */
    private void fill(Building b, BlockConsumers c) {

        /* Items ---------------------------------------------------------- */
        for (Item item : c.items) {
            float cap = b.getMaximumAccepted(item);    // per-block cap
            if (cap > 0f) b.items.set(item, (int)cap); // instantly full
        }

        /* Liquids -------------------------------------------------------- */
        for (Liquid liq : c.liquids) {
            float cap = b.block.liquidCapacity+100f;     // per-block cap
            if (cap > 0f && b.liquids.get(liq) < cap) {
                b.liquids.set(liq, cap); // only fill if not already full
            }
        }
    }

    /* --------------------------------------------------------------------- */
    /* Helpers                                                               */
    /* --------------------------------------------------------------------- */
    private static boolean isHandled(Block b) {
        return b instanceof Separator
            || b instanceof GenericCrafter
            || b instanceof PowerGenerator
            || b instanceof ConsumeGenerator
            || b instanceof NuclearReactor
            || b instanceof BeamDrill
            || b instanceof OverdriveProjector
            || b instanceof ForceProjector;
    }

    /** Pre-computed lists of items/liquids that a block *type* can accept. */
    private static final class BlockConsumers {
        final Seq<Item>   items   = new Seq<>();
        final Seq<Liquid> liquids = new Seq<>();

        BlockConsumers(Block block) {
            for (int i = 0; i < block.itemFilter.length; i++)
                if (block.itemFilter[i]) items.add(Vars.content.item(i));

            for (int i = 0; i < block.liquidFilter.length; i++)
                if (block.liquidFilter[i]) liquids.add(Vars.content.liquid(i));
        }
    }
}
