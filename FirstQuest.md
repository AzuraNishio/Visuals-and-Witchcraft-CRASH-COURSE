For your FIRST QUEST....
# Basic Rendering and Setup! ⋆˚☆˖°⋆｡° ✮˖ ࣪ ⊹⋆.˚
***
## Setup

We'll add the LazuliLib library!\
**In build.gradle**
```groovy
    repositories {
        maven { url 'https://jitpack.io' }
    }
	
    dependencies {
        // And the LazuliLib dependencie
        implementation 'com.github.AzuraNishio:Lazuli_Lib:2.9.2-mc26.4.1'
    }
```
**In fabric.mod.json**
```json
{
  "depends": {
        "fabricloader": ">=0.20.1",
        "minecraft": "~26.4.1",
        "java": ">=25",
        "fabric-api": "*",
        "lazuli_lib": "*"
    }
}
```
