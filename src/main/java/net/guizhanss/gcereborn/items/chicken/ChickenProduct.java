package net.guizhanss.gcereborn.items.chicken;

import java.util.Locale;

import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;

import org.bukkit.inventory.ItemStack;

import io.github.thebusybiscuit.slimefun4.implementation.Slimefun;

import net.guizhanss.gcereborn.GeneticChickengineering;

import lombok.Getter;

@Getter
public class ChickenProduct {

    private final String name;
    private final ItemStack product;

    @ParametersAreNonnullByDefault
    public ChickenProduct(String name, ItemStack product) {
        this.name = name.toUpperCase(Locale.ROOT);
        this.product = product;
    }

    @ParametersAreNonnullByDefault
    public ChickenProduct(ItemStack product) {
        // A Slimefun item is named by its id (read from the item, so it also works before the item is registered)
        this.name = Slimefun.getItemDataService().getItemData(product)
            .orElseGet(() -> product.getType().name().toUpperCase(Locale.ROOT));
        this.product = product;

    }

    @Nonnull
    public String getProductName() {
        return GeneticChickengineering.getLocalization().getString("products." + name);
    }
}
