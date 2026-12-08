package cc.squall.euphoria.utils.render.components;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public class RectComponent extends Component {

    private final int color;

    public RectComponent(float x, float y, float width, float height, int color) {
        super(x, y, width, height);
        this.color = color;
    }

    @Override
    public void draw(GuiGraphicsExtractor graphics, float partialTick) {
        graphics.fill((int) x, (int) y, (int) (x + width), (int) (y + height), color);
    }
}
