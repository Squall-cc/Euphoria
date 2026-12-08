package cc.squall.euphoria.features.impl.render;

import cc.squall.euphoria.features.Feature;
import cc.squall.euphoria.utils.render.ColorUtil;
import cc.squall.euphoria.utils.render.animation.Animation;
import cc.squall.euphoria.utils.render.animation.Easing;
import cc.squall.euphoria.utils.render.components.Lifecycle;
import cc.squall.euphoria.utils.render.components.TextComponent;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class HUD extends Feature {
    private static final String name = "euphoria";
    private static final int watermarkX = 8;
    private final Animation watermarkAnim = new Animation(Easing.CIRC_OUT, 400);

    public HUD() {
        super("HUD", "Renders various informative/decorative elements on your screen", Category.Render);
    }
    // idk if "things" is a good choice here

    @Override
    public void onRender2d(GuiGraphicsExtractor graphics, float partialTick) {
        int width = mc.font.width(name);
        int x = (int) (-width + watermarkAnim.get(width + watermarkX));

        Lifecycle lifecycle = new Lifecycle();
        lifecycle.add(new TextComponent(mc.font, name, x, 10, ColorUtil.toRGBA(ColorUtil.ACCENT)));
        lifecycle.draw(graphics, partialTick);
    }

    @Override
    public void onEnable() {
        watermarkAnim.set(0);
    }
}
