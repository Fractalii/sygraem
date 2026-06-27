package io.fracta.sygraem.utility;

import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;

public class TextureUtils {
    public static Texture combineTextures(Texture texture1, Texture texture2) {
        texture1.getTextureData().prepare();
        Pixmap pixmap1 = texture1.getTextureData().consumePixmap();

        texture2.getTextureData().prepare();
        Pixmap pixmap2 = texture2.getTextureData().consumePixmap();
        pixmap1.drawPixmap(pixmap2, 0, 0);
        pixmap1.drawPixmap(
            pixmap2,
            0, 0,
            pixmap2.getWidth(), pixmap2.getHeight(),
            0, 0,
            700,
            933
        );
        texture1.getTextureData().prepare();
        pixmap1.drawPixmap(texture1.getTextureData().consumePixmap(), 0, 0);
        Texture textureResult = new Texture(pixmap1);

        pixmap1.dispose();
        pixmap2.dispose();
        texture1.dispose();
        texture2.dispose();

        return textureResult;
    }
}
