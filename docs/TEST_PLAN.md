# Smart Survival QA checklist

Use Minecraft 1.21.1 and a matching NeoForge 21.1.x installation. Install the mod on both client and dedicated server when testing multiplayer. Always back up worlds.

## Load
- [ ] Mod appears in mod list; no loader errors.
- [ ] Configuration file is generated and valid.
- [ ] Dedicated server starts with mod installed.

## Durability guard
- [ ] Tool at threshold cannot break blocks.
- [ ] Tool above threshold can break blocks.
- [ ] Creative mode is unaffected.
- [ ] Disabling protection permits normal break behavior.
- [ ] Action-bar warning is visible without excessive spam.

## Vein mining
- [ ] Sneak-mining diamond ore breaks matching connected ore.
- [ ] Normal mining without sneaking breaks only one block.
- [ ] Mixed ore types do not chain.
- [ ] Limits are enforced.
- [ ] Tool durability and drops behave correctly.
- [ ] Protected blocks/claims cannot be broken by the extra block-break path.
- [ ] Chunk borders do not force-load distant chunks.

## Tree felling
- [ ] Sneak-chopping a leaf-covered oak trunk removes matching connected logs.
- [ ] Non-sneak chopping leaves other logs intact.
- [ ] Nearby wooden structures are not unexpectedly damaged.
- [ ] Other log types are not removed.
- [ ] Configured block cap and durability guard are respected.
- [ ] Protection/claim mods still block unauthorized breaking.

## Performance and regression
- [ ] Large connected structures do not freeze the server.
- [ ] Two players mining concurrently do not cause duplication or desync.
- [ ] Inventory, XP, enchantments and drops behave as expected.
- [ ] Mod-disabled behavior matches vanilla.

A successful CI build is **not** a substitute for this checklist.
