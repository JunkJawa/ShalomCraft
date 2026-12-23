# ShalomCraft changelog

Bump `mod_version` in `gradle.properties` for every release you hand to other people.
Install the same version on the server and on every client.

## 0.5.3
- New: Silver Kiddush Cup, alongside the gold one. Same cup, crafted from silver nuggets (or iron nuggets if you don't have a silver-adding mod) instead of gold
- Kiddush Cup is now placeable. Set it down and it stands as a small cup on the ground; whatever liquid it's holding shows inside it, tinted to that fluid's real color. Right click it with any fluid container (a bucket, another cup) to fill or drain it like a tiny cauldron, or empty-handed to drink straight from it where it stands. Breaking it gives back a cup carrying whatever was still in it
- Held-item behavior is unchanged: right-click a fluid source to fill it, right-click again to drink

## 0.5.2
- New: Kiddush Cup. A small gold goblet, crafted from gold nuggets, that works with any liquid already in the game, not just a wine the mod doesn't have yet. Right-click a water source (or anything else that exposes a fluid — a Create tank, for instance) to fill it, right-click again to drink it down. One cup's worth at a time. No blessing effect yet; that arrives with wine, so it's just a drink for now
- This is the first piece of the wine/Kiddush plan: the cup itself, built to hold whatever liquid shows up next, instead of being hard-coded to one drink

## 0.5.1
- Kippah and tallit now render properly in the Accessories Hat and Cape slots: they use Accessories' built-in armor-slot renderer, so the real worn texture (and the tallit's tassel swing) shows up there instead of a floating flat icon. Accessories is an optional dependency; without it the mod behaves exactly as before, armor slots only
- Needs Accessories 1.1.0-beta.54 or newer for 1.21.1 (what the pack already runs)

## 0.5.0
- Kippah: deeper texture detail. Visible knit/crochet ribbing on the crown and band, a light to dark gradient on the gold rim instead of one flat color, a few lighter flecks so the knit does not look perfectly even. Same ribbing carried into the inventory icon
- Tallit: the tzitzit (corner tassels) now have a small worn-model lean, not real cloth physics. They trail opposite your recent horizontal movement, like a pendulum lagging a step behind, instead of staying perfectly rigid. This only applies when worn in the chestplate slot; the Accessories cape slot still uses the default item rendering (see below)
- Found while building this: Accessories' default renderer (used when no custom renderer is registered) floats the item's plain icon model near the slot, not the full worn armor texture. So the kippah and tallit's armor textures, old and new, only show their real detail when worn in the vanilla Hat/Cape... er, Helmet/Chestplate armor slots. A custom Accessories renderer to carry the real worn look into the Hat and Cape accessory slots is the next piece of this, not yet done

## 0.4.1
- Kippah and tallit now fit Accessories slots: kippah in the Hat slot, tallit in the Cape slot. They still work as armor if you prefer. Note: the worn look in the Accessories slots uses the mod's default item rendering, so tell us how it looks and we will tune it
- Visual polish: kippah and tallit icons redrawn with shading, gold rim and neckband, tassels. Worn textures gained cloth pleats, a gold neckband, a wide and thin stripe pair, and a gold crown button on the kippah

## 0.4.0
- Fruit gems: sugar coated fruit jellies in six colours (cherry, orange, lemon, lime, blueberry, grape). 2 sugar and 1 matching dye make 4 gems. Eating one gives a random good effect
- Dreidel: right click to spin it. It animates while spinning, then lands on nun, gimel, hay or shin and tells everyone nearby
- Shofar: made from a goat horn and leather, hold right click to blast it. The sound is a synthesized placeholder, replace sounds/shofar.ogg with a real recording any time
- Goat hide: shear an adult goat (the goat is not hurt, the hide regrows after 5 minutes). Cook hide in a furnace, smoker or campfire to get parchment
- Torah scroll: 2 parchment, 2 sticks, ink sac and string. Placeable on tables, desks and any block with a flat top, and breakable
- Ner tamid: a lamp that hangs from the ceiling and never goes out
- Banner pattern items stay as in 0.3.0

## 0.3.0
- Menorah candles are lit one at a time: right click a candle with flint and steel or a fire charge, empty hand puts it out. Light level grows with the number of lit candles
- Shabbat candlesticks in gold and silver, two candles lit one at a time, same controls
- Mezuzah in gold and silver, mounts on the side of a block on a slant. Right click with an empty hand to flip the slant
- Anything in the item tag `shalomcraft:candle_lighters` can light candles, add modded lighters with a data pack
- Banner: bolder, exactly centred Star of David. New loom patterns for the Israeli stripes (top and bottom) and Israeli side stripes
- Tallit: visible tzitzit hanging from the corners
- Menorah and candlesticks now need a block under them

## 0.2.0
- Kippah (head slot) and tallit (chest slot): dyeable in a crafting grid with any dye, stripes, trim and fringe stay undyed
- Kippah: 2 white wool in a row. Tallit: 6 white wool and 2 string

## 0.1.1
- Menorah: candles centred over the base and stem, wicks added, item icon fixed
- Star of David banner pattern (loom item) and Israeli stripes, with banner and shield textures
- Craftable Israeli flag banner (white banner and two blue dye)

## 0.1.0
- First release: challah, latkes, matzo, matzo ball soup, gefilte fish, rugelach, babka, gelt, afikomen
- Bagel line with cream cheese and lox toppers
- Decorative menorah block and a ShalomCraft creative tab
