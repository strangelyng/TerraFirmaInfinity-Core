## [Unreleased]

### Additions

#### New Machines and Multiblocks
The Electric Loom is a new singleblock machine used for weaving threads and fibers into cloth.

The Industrial Arc Furnace is a new multiblock for producing molten metals such as Stainless Steel with a new machine part, the Electrode Holder. The Electrode Holder functions similarly the Rotor Holder part used in large turbines. In order to perform recipes, the Industrial Arc Furnace requires an Electrode item to be inserted into the holder. While working, the electrode gradually takes damage, so a steady supply of replacements is required to upkeep the machine. Higher tier Electrode Holder reduce the rate of durability loss on the Electrode Item, while different Electrode Materials offer energy usage discounts on recipes.

The Rotary Kiln is a new multiblock for bulk roasting that comes equipped with a new machine part, the Fuel Bus/Fuel Hatch. This new multiblock part takes in item and fluid fuels respectively. The Rotary Kiln burns fuel in order to process recipes. Solid fuels are mostly carbon-based (charcoal, coal, coke, anthracite), while available liquid fuels can be viewed in the recipe viewer by looking at uses (U) for the Fuel Hatch. Recipes at energy tiers > LV consume fuels faster.
- The Rotary Kiln also has an Electric variant which uses resistive coils in place of fuels to process the same recipes. Performing the same recipe as a fueled Rotary Kiln also requires 4 times the EU, effectively a single overclock for no duration bonus.

The Induction Furnace is a new multiblock for producing molten metals via electromagnetic induction. It is particularly well suited to mixing reactive metals, those with high melting points, and precision alloys. The Induction Furnace multiblock features one new key component, the Crucible. Crucibles come in various different materials, similar to Coils. Each crucible has a different max operating temperature which determines the recipes that can be performed in it. Some recipes also require specialty crucibles depending on the reactivity of the metals involved. The secondary key requirement for operation is a continuous supply of Distilled Water. This is used to cool the Induction Coil Assembly that wraps around the crucible as current passes through it. If the supply of distilled water runs out, the induction coil blocks can be damaged and require replacement. The damaged coils can be recycled to recover some of their components.

The Air Vent Cover has been reworked to pull in different types of air according to the dimension where it is located.

Fluidized Bed Reactor (WIP, may be removed)

#### New Ores and Materials
Added ingots for the elements Rhenium and Germanium. Rhenium is used in WRe Alloy (Tungsten-Rheneium), a new high-tier resistive material used for coils, while Germanium is an early semiconductor material.

Added Silicon Carbide, a high quality refactory material, and Ferrovanadium and Ferrosilicon.

Added Vanadinite, a new mineral source of both Lead and Vanadium.

Added Amosite, a new type of Asbestos used for the production of Asbestos fibers and meshes.

Added unique stone dust types for different types of rocks included in TFC.

Added two new early polymers/plastics: Bakelite and Phenolic Resin. Bakelite is used in place of Polyethylene in LV.

#### New Items
Three new LV batteries have been added, replacing the default set with Lead-Acid, Nickel-Iron, and Nickel-Cadmium batteries. These work just like regular batteries, only their production process is slightly more complex.

#### Embers Integration
Implemented Ember support for GregTech machines, along with Ember Input and Output Hatches, and tiered Ember Emitters and Ember Receptors.

### Changes

#### TerraFirmaInfinity
Removed the powder TagPrefix, replacing the role of TFC's powders entirely with GT's Small Dusts TagPrefix.

#### GregTech
Adjusted tool damage values to better align with TFC's.

Tool item models now support MaterialIconSets, allowing different icon sets to use different textures for tools.

Adjusted Super Tank and Super Chest capacities.

Removed Aluminium and Lithium Dust byproducts from ore byproducts.

Removed differing grades of Anthracite, Coke, Coal, and Lignite, these three materials come only in a single grade now.

Updated IO and UI layouts for various recipe types.

#### Create
Mechanical arms can now interact with TFC's Crucible and Charcoal Forge to insert items, and remove solidified metal items from Mold Tables.

#### TerraFirmaCraft
The Prospector's Pick has been reworked to behave like the Propick in TerraFirmaGreg.

Molten metals inserted into Mold Tables from non-TFC sources (GregTech Drums/Pipes, Create Pumps) now have heat data assigned according to the melting temperature of the fluid. No more insta-cooling ingots with a drum buffer.

### New Dependencies
#### Content Mods
- FTB Quests
- FTB Teams

#### Libraries
- Architectury
- FTB Library

### Misc
Added spotless auto-formatter

## [0.0.4]
This version is a massive restructuring, that began with a complete wipe of the project shortly after the release of v0.0.3.

### Additions
- Added TagPrefixes:
  - TFC and GT Tool heads
  - TFC stone types and sand colors (for Ores)
  - TFC metal items, including oxidizables
  - Small, Poor, and Rich ore items (a la TFC)
  - Powders: A fine dust
  - Aspectus
- Added TFC stone types to GT COBBLE_BLOCKS map for compat with the Miner.
- Added MaterialIconTypes:
  - TFC and GT tool heads
  - Poor and Rich ore items
- Added MaterialIconSets:
  - Hallowed, Soulstained, Malignant
  - Botryoidal, Cubic, Octahedral, Tabular (for ore blocks)
- Added TFCProperty for handling GT Materials that interact with TFC systems, namely melting and forging.
- Added ToolBehaviors and ToolTypes for TFC's Chisel and Mace
- Added additional tiers to GT Electrical Tools, up to IV
- Added Elements
  - Ember
- Added Materials
  - Mod Integration: 
    - Pewter (Eidolon: Repraised)
    - Dawnstone, Ember (Embers)
    - Fluix (AE2)
    - Weak Steels, Pig Iron, Kaolinite (TFC)
    - Hallowed Gold, Malignant Pewter, Soulstained Steel (Malum)
  - Ore Materials: 
    - Acanthite (Silver Sulfide)
    - Arsenopyrite (Iron-Arsenic Sulfide)
    - Bismuthinite (Bismuth Sulfide)
    - Columbite (Niobium Oxide)
    - Cryolite (for Hall-Héroult process)
    - Fluorite (Calcium Fluoride)
    - Hafnon (Hafnium Silicate)
    - Millerite (Nickel Sulfide)
    - Petalite (Lithium-Aluminum Silicate)
    - Sperrylite (Platinum Arsenide)
    - Thorianite (Thorium Oxide)
    - Thorite (Thorium Silicate)
    - Wolframite (Tungsten Oxide)
    - Zircon (Zirconium Silicate)
    - Anthracite (Dense, High-Grade Coal)
    - Lignite (Low-Grade Coal)
  - Compound Materials:
    - Alumina (Aluminum Oxide)
    - Beryllia (Beryllium Oxide)
    - Chromium Oxide
    - Hydrogen Chloride, Hydrogen Fluoride (Gases)
  - Rock Materials: (defined but not yet implemented)
    - FelsicIgneous
    - IntermediateIgneous
    - MaficIgneous
    - ClasticSedimentary
    - CarbonateSedimentary
    - SiliceousSedimentary
    - Metamorphic
- Added MaterialFlags:
  - GENERATE_DOUBLE_INGOT: To generate double ingot items, primarily used by TFC
  - TFC_CASTABLE: For materials that can be cast into tool heads using TFC molds
  - HAS_TFC_OXIDIZATION: For oxidizable TFC materials
  - HAS_TFC_ARMOR: For TFC materials with armor (KubeJS recipe generation)
  - Various flags for generating GT tool heads for materials without requiring the material to have that tool type.
- Added Multiblocks (WIP)
  - Electrolytic Cell: A large electrolyzer for complex electrolysis recipes (for later electrolysis overhaul)
  - Spiral Separator: A bulk ore washer that only costs water (for later oreproc overhaul)
  - Metallurgical Convertor: For bulk processing of molten pig iron and copper mattes into Steel and Blister Copper
  - Flash Furnace: For producing nonferrous metals from sulfide ores, uses distillation tower logic for dynamic sulfur recovery
- Added Machines
  - Roaster: For roasting ores
- Added Bismuth Bronze and Black Bronze Drums and Crates
- Added ULV Super Tank and ULV Super Chest (these may be replaced by dynamic multiblock containers)
- Added Components and Covers
  - ULV-Tier Steam Motor, Piston, Conveyor, and Pump for early game item and fluid transfer
  - Air Vent Cover: Gradually imports air into the attached machine
- Added Blocks:
  - Dwarven Machine Casing, Lead Machine Casing, Lead Pipe Casing, Bricked Lead Casing
  - High Pressure Steam Machine Casing
  - Stainless Steel Pipe Casing
  - Anthracite: Used as an ore block, like TFC's Lignite or Bituminous Coal
- Added Laterite Blocks: Bauxite, Garnierite, Limonite (WIP)
  - These are dirt and grass-like deposit blocks, they function similarly to TFC's gravel deposits.
- Added Ore Vein Info EMI Category (Credits to TerraFirmaGreg!)

### Changes
- Changed mod id to 'tfinfinity'
- Many GT material modifications
  - Added ingots and BlastProperty to Hafnium, Zirconium
  - Remove BlastProperty from low-tier TFC alloys (bronzes, etc.)
  - Lowered BlastTemperature for TFC colored steels to Cupronickel range, and adjusted fluid temperatures accordingly
  - Applied SetIgnored for pre-existing material items
  - Removed Ore Property from many Native Metals
    - Aluminium, Beryllium, Cobalt, Iron, Lead, Lithium, Molybdenum, Neodymium, Nickel, Plutonium-239, Thorium, Tin
  - Removed Ore Property from unused Ores
    - Electrotine, Soapstone, Tungstate
    - Coal: Coal is coal, it occurs as a single ore block supplied by TFC
  - Added Ore Property to Borax, missing garnets (Andradite and Uvarovite)
  - Carbon, Graphite: Added rods
  - Wrought Iron: Macerates into Iron, Removed Fluid Property
  - Annealed Copper: Macerates into Copper, Removed Fluid Property
  - Salt: Added Molten Fluid
  - Mercury: Added Gas/Vapor (for Mercury Vapor Turbines, yet to be implemented)
  - Modified Ore Byproducts
    - Molybdenum to Molybdenite
    - Chromium to Chromite
    - Thorium to Thorianite/Thorite
    - Niobium to Columbite
    - Tantalum to Tantalite
  - Modified Material Components of Alunite, Sodalite, Lazurite, and Lepidolite for improved accuracy 
  - Modified Material Components of Corundum (Ruby, Sapphire) to reference new material Alumina
- Adjusted IO amounts for Arc Furnace and Electrolyzer recipes
- Reduced Quantum Tank, Quantum Chest default capacities
- Remove secondary material info from Wrench and Wirecutter tool heads
- Disabled Ore Block recipes as they clutter recipe viewers and the blocks are unobtainable

### Misc
- Added python scripts for generating ore json files from built in dicts, or by importing from CSV.

## [0.0.3]
### Changes
- Setup Elements, Materials, MaterialFlags, MaterialIconType, and TagPrefix classes
- Added Elements and Materials for certain items included in Dependencies
- Setup Lang Datagen

### New Dependencies
#### Content Mods
- Applied Energistics 2
- Create
- Eidolon : Repraised
- Embers Re-Ignited
- Malum
- ArborFirmaCraft
- Beneath
- Firmalife
- KubeJS

#### Libraries
- Curios (Malum, Eidolon : Repraised, Embers Re-Ignited)
- GuideME (AE2)
- Ponder, Flywheel (Create)
- Lodestone (Malum)
- Rhino (KubeJS)

## [0.0.2]
### Changes
- Added dependencies
  - GTM + deps
- Gradle refactor
- Packages refactor

## [0.0.1]
### Changes
- initial release