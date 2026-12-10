package androidx.compose.p005ui.res;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.compose.p005ui.graphics.vector.ImageVector;
import androidx.compose.p005ui.graphics.vector.compat.AndroidVectorParser;
import androidx.compose.p005ui.graphics.vector.compat.XmlVectorParser_androidKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0018\u00010\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "theme", "res", "Landroid/content/res/XmlResourceParser;", "parser", "", "changingConfigurations", "Landroidx/compose/ui/res/ImageVectorCache$ImageVectorEntry;", "a", "(Landroid/content/res/Resources$Theme;Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Landroidx/compose/ui/res/ImageVectorCache$ImageVectorEntry;", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class VectorResources_androidKt {
    /* JADX INFO: renamed from: a */
    public static final ImageVectorCache.ImageVectorEntry m21602a(Resources.Theme theme, Resources resources, XmlResourceParser xmlResourceParser, int i3) throws XmlPullParserException, IOException {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        AndroidVectorParser androidVectorParser = new AndroidVectorParser(xmlResourceParser, 0, 2, null);
        ImageVector.Builder builderM19105a = XmlVectorParser_androidKt.m19105a(androidVectorParser, resources, theme, attributeSetAsAttributeSet);
        int iM19111g = 0;
        while (!XmlVectorParser_androidKt.m19108d(xmlResourceParser)) {
            iM19111g = XmlVectorParser_androidKt.m19111g(androidVectorParser, resources, attributeSetAsAttributeSet, theme, builderM19105a, iM19111g);
            xmlResourceParser.next();
        }
        return new ImageVectorCache.ImageVectorEntry(builderM19105a.m18833f(), i3);
    }
}
