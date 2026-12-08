package cc.squall.euphoria.utils.render.components;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public abstract class Component {

    protected float x;
    protected float y;
    protected float width;
    protected float height;

    protected Component(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public abstract void draw(GuiGraphicsExtractor graphics, float partialTick);

    public float x() {
        return x;
    }

    public float y() {
        return y;
    }

    public float width() {
        return width;
    }

    public float height() {
        return height;
    }

    public float centerX() {
        return x + width / 2f;
    }

    public float centerY() {
        return y + height / 2f;
    }

    public void setPosition(float x, float y) {
        this.x = x;
        this.y = y;
    }
}
