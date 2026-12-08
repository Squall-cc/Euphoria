package cc.squall.euphoria.utils.render.components;

import net.minecraft.client.gui.GuiGraphicsExtractor;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class Lifecycle {

    public final List<Component> list = new ArrayList<>();

    public Lifecycle add(Component... components) {
        list.addAll(Arrays.asList(components)); // why is intellij so goated :drooling_face:
        return this;
    }

    public void clear() {
        list.clear();
    }

    public void draw(GuiGraphicsExtractor graphics, float partialTick) {
        for (Component component : list) {
            component.draw(graphics, partialTick);
        }
    }
}
