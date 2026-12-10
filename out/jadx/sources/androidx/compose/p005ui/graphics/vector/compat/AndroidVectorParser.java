package androidx.compose.p005ui.graphics.vector.compat;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.compose.p005ui.graphics.vector.PathParser;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.res.ComplexColorCompat;
import androidx.core.content.res.TypedArrayUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0018\u00010\u000eR\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0001\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0001\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J/\u0010\"\u001a\u00020!2\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0001\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020!¢\u0006\u0004\b\"\u0010#J%\u0010%\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001e¢\u0006\u0004\b%\u0010&J%\u0010'\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0004¢\u0006\u0004\b)\u0010*J%\u0010,\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u001e¢\u0006\u0004\b,\u0010&J?\u0010.\u001a\u00020-2\u0006\u0010\u0017\u001a\u00020\u00142\f\u0010\u000f\u001a\b\u0018\u00010\u000eR\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0001\u0010\u001a\u001a\u00020\u00042\b\b\u0001\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b.\u0010/J7\u00101\u001a\u0004\u0018\u0001002\u0006\u0010\u0017\u001a\u00020\u00142\f\u0010\u000f\u001a\b\u0018\u00010\u000eR\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0001\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b5\u00106J\u001a\u00108\u001a\u00020!2\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b8\u00109R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010:\u001a\u0004\b;\u0010<R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010=\u001a\u0004\b>\u00106\"\u0004\b?\u0010\u000bR\u0014\u0010B\u001a\u00020@8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b'\u0010A¨\u0006C"}, m150671d2 = {"Landroidx/compose/ui/graphics/vector/compat/AndroidVectorParser;", "", "Lorg/xmlpull/v1/XmlPullParser;", "xmlParser", "", "config", "<init>", "(Lorg/xmlpull/v1/XmlPullParser;I)V", "resConfig", "", "l", "(I)V", "Landroid/content/res/Resources;", "res", "Landroid/content/res/Resources$Theme;", "theme", "Landroid/util/AttributeSet;", "set", "", "attrs", "Landroid/content/res/TypedArray;", CampaignEx.JSON_KEY_AD_K, "(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;", "typedArray", "", "attrName", "resId", "defaultValue", "h", "(Landroid/content/res/TypedArray;Ljava/lang/String;II)I", "", "g", "(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/res/TypedArray;Ljava/lang/String;IZ)Z", "index", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/res/TypedArray;IF)F", "c", "(Landroid/content/res/TypedArray;II)I", "i", "(Landroid/content/res/TypedArray;I)Ljava/lang/String;", "defValue", "a", "Landroidx/core/content/res/ComplexColorCompat;", "f", "(Landroid/content/res/TypedArray;Landroid/content/res/Resources$Theme;Ljava/lang/String;II)Landroidx/core/content/res/ComplexColorCompat;", "Landroid/content/res/ColorStateList;", "e", "(Landroid/content/res/TypedArray;Landroid/content/res/Resources$Theme;Ljava/lang/String;I)Landroid/content/res/ColorStateList;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lorg/xmlpull/v1/XmlPullParser;", "j", "()Lorg/xmlpull/v1/XmlPullParser;", "I", "getConfig", "setConfig", "Landroidx/compose/ui/graphics/vector/PathParser;", "Landroidx/compose/ui/graphics/vector/PathParser;", "pathParser", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class AndroidVectorParser {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final XmlPullParser xmlParser;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private int config;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final PathParser pathParser;

    public AndroidVectorParser(XmlPullParser xmlPullParser, int i3) {
        this.xmlParser = xmlPullParser;
        this.config = i3;
        this.pathParser = new PathParser();
    }

    public /* synthetic */ AndroidVectorParser(XmlPullParser xmlPullParser, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(xmlPullParser, (i4 & 2) != 0 ? 0 : i3);
    }

    /* JADX INFO: renamed from: l */
    private final void m19058l(int resConfig) {
        this.config = resConfig | this.config;
    }

    /* JADX INFO: renamed from: a */
    public final float m19059a(TypedArray typedArray, int index, float defValue) {
        float dimension = typedArray.getDimension(index, defValue);
        m19058l(typedArray.getChangingConfigurations());
        return dimension;
    }

    /* JADX INFO: renamed from: b */
    public final float m19060b(TypedArray typedArray, int index, float defaultValue) {
        float f3 = typedArray.getFloat(index, defaultValue);
        m19058l(typedArray.getChangingConfigurations());
        return f3;
    }

    /* JADX INFO: renamed from: c */
    public final int m19061c(TypedArray typedArray, int index, int defaultValue) {
        int i3 = typedArray.getInt(index, defaultValue);
        m19058l(typedArray.getChangingConfigurations());
        return i3;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m19062d(TypedArray typedArray, String attrName, int resId, boolean defaultValue) {
        boolean zM27039a = TypedArrayUtils.m27039a(typedArray, this.xmlParser, attrName, resId, defaultValue);
        m19058l(typedArray.getChangingConfigurations());
        return zM27039a;
    }

    /* JADX INFO: renamed from: e */
    public final ColorStateList m19063e(TypedArray typedArray, Resources.Theme theme, String attrName, int resId) {
        ColorStateList colorStateListM27041c = TypedArrayUtils.m27041c(typedArray, this.xmlParser, theme, attrName, resId);
        m19058l(typedArray.getChangingConfigurations());
        return colorStateListM27041c;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidVectorParser)) {
            return false;
        }
        AndroidVectorParser androidVectorParser = (AndroidVectorParser) other;
        return Intrinsics.m151739e(this.xmlParser, androidVectorParser.xmlParser) && this.config == androidVectorParser.config;
    }

    /* JADX INFO: renamed from: f */
    public final ComplexColorCompat m19064f(TypedArray typedArray, Resources.Theme theme, String attrName, int resId, int defaultValue) {
        ComplexColorCompat complexColorCompatM27043e = TypedArrayUtils.m27043e(typedArray, this.xmlParser, theme, attrName, resId, defaultValue);
        m19058l(typedArray.getChangingConfigurations());
        return complexColorCompatM27043e;
    }

    /* JADX INFO: renamed from: g */
    public final float m19065g(TypedArray typedArray, String attrName, int resId, float defaultValue) {
        float fM27044f = TypedArrayUtils.m27044f(typedArray, this.xmlParser, attrName, resId, defaultValue);
        m19058l(typedArray.getChangingConfigurations());
        return fM27044f;
    }

    /* JADX INFO: renamed from: h */
    public final int m19066h(TypedArray typedArray, String attrName, int resId, int defaultValue) {
        int iM27045g = TypedArrayUtils.m27045g(typedArray, this.xmlParser, attrName, resId, defaultValue);
        m19058l(typedArray.getChangingConfigurations());
        return iM27045g;
    }

    public int hashCode() {
        return (this.xmlParser.hashCode() * 31) + this.config;
    }

    /* JADX INFO: renamed from: i */
    public final String m19067i(TypedArray typedArray, int index) {
        String string = typedArray.getString(index);
        m19058l(typedArray.getChangingConfigurations());
        return string;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final XmlPullParser getXmlParser() {
        return this.xmlParser;
    }

    /* JADX INFO: renamed from: k */
    public final TypedArray m19069k(Resources res, Resources.Theme theme, AttributeSet set, int[] attrs) {
        TypedArray typedArrayM27049k = TypedArrayUtils.m27049k(res, theme, set, attrs);
        m19058l(typedArrayM27049k.getChangingConfigurations());
        return typedArrayM27049k;
    }

    public String toString() {
        return "AndroidVectorParser(xmlParser=" + this.xmlParser + ", config=" + this.config + ')';
    }
}
