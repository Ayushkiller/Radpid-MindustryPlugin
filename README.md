# RapidNew - Mindustry Plugin

A high-performance Mindustry plugin that provides predictive resource management for various building types, ensuring optimal operation by automatically refilling items and liquids.

## Overview

RapidNew is a Mindustry server plugin that automatically manages resource distribution to buildings, eliminating the need for complex conveyor systems for certain building types. The plugin predictively refills consumable resources for production buildings, generators, and defensive structures.

## Features

- **Automatic Resource Management**: Automatically fills items and liquids for supported building types
- **Optimized Performance**: Configurable refresh intervals to balance performance and responsiveness
- **Wide Building Support**: Compatible with separators, crafters, generators, drills, and projectors
- **Smart Caching**: Pre-computed resource requirements for efficient runtime operation

## Prerequisites

- Java 8 or higher
- Gradle (included via wrapper)
- Mindustry v149 or higher

## Building the Plugin

1. Clone the repository:
```sh
git clone https://github.com/Thisiscooliguess/RapidNew.git
cd RapidNew
```

2. Build the project using Gradle:
```sh
./gradlew build
```

The compiled plugin JAR will be located in `build/libs/RapidNew-1.jar`

## Installation

1. Download or build the plugin JAR file
2. Locate your Mindustry server's `config/mods` directory
3. Copy the `RapidNew-1.jar` file into the `config/mods` directory
4. Restart your Mindustry server

## Usage

Once installed, the plugin automatically activates and begins managing resources for supported building types. No additional configuration is required.

### Supported Building Types

- Separators
- Generic Crafters
- Power Generators
- Consume Generators
- Nuclear Reactors
- Beam Drills
- Overdrive Projectors
- Force Projectors

## Configuration

The plugin includes the following default configuration:
- **Refill Interval**: 30 ticks (~0.5 seconds)
- **Resource Capacity**: Automatically fills to maximum capacity per building type

## Development

### Project Structure

```
RapidNew/
├── src/main/java/tower/
│   ├── RapidPredictivePlugin.java    # Main plugin class
│   └── BlockConsumersCache.java       # Resource cache utility
├── src/main/resources/
│   └── plugin.json                    # Plugin metadata
├── build.gradle.kts                   # Build configuration
└── README.md                          # This file
```

### Running Tests

```sh
./gradlew test
```

### Code Style

This project follows standard Java conventions with clear documentation and modular design principles.

## Authors

**Ayush Kumar (Alpfha)** - *Lead Developer* - [Ayushkiller](https://github.com/Ayushkiller)

## License

This project is licensed under the MIT License - see the LICENSE.md file for details.

## Acknowledgments

- Built for the Mindustry game community
- Uses the Mindustry modding API
- Thanks to all contributors and testers
