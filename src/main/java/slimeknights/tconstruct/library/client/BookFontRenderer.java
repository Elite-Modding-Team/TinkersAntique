package slimeknights.tconstruct.library.client;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import slimeknights.mantle.client.gui.book.TextDataRenderer;

/**
 * Font renderer of the tinker books. Text is drawn and measured one character at a time at whole advances, so the drawn
 * text always matches the layout of the book, whichever font renderer does the drawing. Any other text is handled by
 * {@link CustomFontRenderer}.
 */
@SideOnly(Side.CLIENT)
public class BookFontRenderer extends CustomFontRenderer {

  public BookFontRenderer(GameSettings gameSettingsIn, ResourceLocation location, TextureManager textureManagerIn) {
    super(gameSettingsIn, location, textureManagerIn);
  }

  @Override
  public int getStringWidth(String text) {
    if(text == null || !TextDataRenderer.canDrawGlyphs(this)) {
      return super.getStringWidth(text);
    }
    return (int) TextDataRenderer.getDrawnWidth(text, this);
  }

  @Override
  public int drawString(String text, float x, float y, int color, boolean dropShadow) {
    if(text == null || !TextDataRenderer.canDrawGlyphs(this)) {
      return super.drawString(text, x, y, color, dropShadow);
    }
    GlStateManager.pushMatrix();
    GlStateManager.translate(x, y, 0);
    TextDataRenderer.drawGlyphs(this, text, color, dropShadow, (part, partX, partColor, partShadow) -> super.drawString(part, partX, 0, partColor, partShadow));
    GlStateManager.popMatrix();
    return (int) x + getStringWidth(text);
  }
}
