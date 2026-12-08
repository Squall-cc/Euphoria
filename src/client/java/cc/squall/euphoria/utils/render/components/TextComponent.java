package cc.squall.euphoria.utils.render.components;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class TextComponent extends Component {

    private final Font mcFont;
    private final String text;
    private final int color;
    private final boolean shadow;

    public TextComponent(Font font, String text, float x, float y, int color, boolean shadow) {
        super(x, y, font.width(text), font.lineHeight);
        this.mcFont = font;
        this.text = text;
        this.color = color;
        this.shadow = shadow;
    }

    public TextComponent(Font font, String text, float x, float y, int color) {
        this(font, text, x, y, color, true);
    }

    @Override
    public void draw(GuiGraphicsExtractor graphics, float partialTick) {
        graphics.text(mcFont, text, (int) x, (int) y, color, shadow);
    }
}
