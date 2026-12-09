# Definiton
As with all recipes, your milling recipes should be defined in `data/[namespace]/recipe`, and are usually
formatted like `[result]_from_[ingredient]_milling.json`.

Take `flour_from_wheat_milling.json`, for example:
```
{
  "type": "bountifulfares:milling",
  "ingredient": {
    "item": "minecraft:wheat"
  },
  "primary": {
    "count": 2,
    "id": "bountifulfares:flour"
  },
  "primary_category": "materials",
  "primary_group": "flour",
  "secondary": {
    "count": 1,
    "id": "bountifulfares:plant_meal"
  },
  "secondary_group": "plant_meal"
}
```

The following are the main fields for a gristmill recipe:
- `"ingredient"` - the item that should be put in the input slot to produce the output.
- `"primary"` - the item stack to be output into the first slot.
- `"primary_category"` - the category the first output should appear in the Recipe Book. Can ONLY be either `"materials"` or `"minerals"`.
- `"primary_group"` (optional) - the group that the primary output will be included in.

Additionally, when adding a secondary output, you will use the following fields:
- `"secondary"` - the item stack to be output into the secondary slot.
- `"secondary_category"` - the category the secondary output should appear in the Recipe Book. Can ONLY be either `"materials"` or `"minerals"`.
- `"secondary_group"` (optional) - the group that the secondary output will be included in.

Of course, if you're only adding one output item, the secondary fields can remain blank.