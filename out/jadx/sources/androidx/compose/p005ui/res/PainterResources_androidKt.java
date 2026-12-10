package androidx.compose.p005ui.res;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import androidx.compose.p005ui.graphics.ImageBitmap;
import androidx.compose.p005ui.graphics.painter.BitmapPainter;
import androidx.compose.p005ui.graphics.painter.Painter;
import androidx.compose.p005ui.graphics.vector.ImageVector;
import androidx.compose.p005ui.graphics.vector.VectorPainterKt;
import androidx.compose.p005ui.graphics.vector.compat.XmlVectorParser_androidKt;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a3\u0010\u000b\u001a\u00020\n2\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"", "id", "Landroidx/compose/ui/graphics/painter/Painter;", "c", "(ILandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/painter/Painter;", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "theme", "res", "changingConfigurations", "Landroidx/compose/ui/graphics/vector/ImageVector;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/res/Resources$Theme;Landroid/content/res/Resources;IILandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/vector/ImageVector;", "", "path", "Landroidx/compose/ui/graphics/ImageBitmap;", "a", "(Ljava/lang/CharSequence;Landroid/content/res/Resources;I)Landroidx/compose/ui/graphics/ImageBitmap;", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PainterResources_androidKt {
    /* JADX INFO: renamed from: a */
    private static final ImageBitmap m21594a(CharSequence charSequence, Resources resources, int i3) {
        try {
            return ImageResources_androidKt.m21587a(ImageBitmap.INSTANCE, resources, i3);
        } catch (Exception e3) {
            throw new ResourceResolutionException("Error attempting to load resource: " + ((Object) charSequence), e3);
        }
    }

    /* JADX INFO: renamed from: b */
    private static final ImageVector m21595b(Resources.Theme theme, Resources resources, int i3, int i4, Composer composer, int i5) throws XmlPullParserException, IOException {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(21855625, i5, -1, "androidx.compose.ui.res.loadVectorResource (PainterResources.android.kt:91)");
        }
        ImageVectorCache imageVectorCache = (ImageVectorCache) composer.mo14900C(AndroidCompositionLocals_androidKt.m21077h());
        ImageVectorCache.Key key = new ImageVectorCache.Key(theme, i3);
        ImageVectorCache.ImageVectorEntry imageVectorEntryM21589b = imageVectorCache.m21589b(key);
        if (imageVectorEntryM21589b == null) {
            XmlResourceParser xml = resources.getXml(i3);
            if (!Intrinsics.m151739e(XmlVectorParser_androidKt.m19114j(xml).getName(), "vector")) {
                throw new IllegalArgumentException("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
            }
            imageVectorEntryM21589b = VectorResources_androidKt.m21602a(theme, resources, xml, i4);
            imageVectorCache.m21591d(key, imageVectorEntryM21589b);
        }
        ImageVector imageVector = imageVectorEntryM21589b.getImageVector();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return imageVector;
    }

    /* JADX INFO: renamed from: c */
    public static final Painter m21596c(int i3, Composer composer, int i4) {
        Painter bitmapPainter;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(473971343, i4, -1, "androidx.compose.ui.res.painterResource (PainterResources.android.kt:57)");
        }
        Context context = (Context) composer.mo14900C(AndroidCompositionLocals_androidKt.m21076g());
        composer.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
        Resources resources = context.getResources();
        TypedValue typedValueM21599b = ((ResourceIdCache) composer.mo14900C(AndroidCompositionLocals_androidKt.m21078i())).m21599b(resources, i3);
        CharSequence charSequence = typedValueM21599b.string;
        boolean z2 = true;
        if (charSequence == null || !StringsKt.m158017b0(charSequence, ".xml", false, 2, null)) {
            composer.mo14936q(-802884675);
            Object theme = context.getTheme();
            boolean zMo14935p = composer.mo14935p(charSequence);
            if ((((i4 & 14) ^ 6) <= 4 || !composer.mo14940u(i3)) && (i4 & 6) != 4) {
                z2 = false;
            }
            boolean zMo14935p2 = zMo14935p | z2 | composer.mo14935p(theme);
            Object objMo14909L = composer.mo14909L();
            if (zMo14935p2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = m21594a(charSequence, resources, i3);
                composer.mo14902E(objMo14909L);
            }
            bitmapPainter = new BitmapPainter((ImageBitmap) objMo14909L, 0L, 0L, 6, null);
            composer.mo14933n();
        } else {
            composer.mo14936q(-803040357);
            bitmapPainter = VectorPainterKt.m19039h(m21595b(context.getTheme(), resources, i3, typedValueM21599b.changingConfigurations, composer, (i4 << 6) & 896), composer, 0);
            composer.mo14933n();
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return bitmapPainter;
    }
}
