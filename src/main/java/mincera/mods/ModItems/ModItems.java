package mincera.mods.ModItems;

import net.minecraft.item.Item;
import net.minecraft.util.Identifier;
import net.minecraft.registry.Registry;
import net.minecraft.registry.Registries;
import mincera.mods.First_mod;

public class ModItems {
    public static Item register(String id, Item item){
        Identifier ItemID = Identifier.of(First_mod.MOD_ID, id);
        return Registry.register(Registries.ITEM, ItemID, item);
    }
}
