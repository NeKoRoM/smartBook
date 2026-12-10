package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.annotation.RestrictTo;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo
public final class ComplexColorCompat {

    /* JADX INFO: renamed from: a */
    private final Shader f35406a;

    /* JADX INFO: renamed from: b */
    private final ColorStateList f35407b;

    /* JADX INFO: renamed from: c */
    private int f35408c;

    private ComplexColorCompat(Shader shader, ColorStateList colorStateList, int i3) {
        this.f35406a = shader;
        this.f35407b = colorStateList;
        this.f35408c = i3;
    }

    /* JADX INFO: renamed from: a */
    private static ComplexColorCompat m26969a(Resources resources, int i3, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        XmlResourceParser xml = resources.getXml(i3);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.hashCode();
        if (name.equals("gradient")) {
            return m26972d(GradientColorInflaterCompat.m27002b(resources, xml, attributeSetAsAttributeSet, theme));
        }
        if (name.equals("selector")) {
            return m26971c(ColorStateListInflaterCompat.m26962b(resources, xml, attributeSetAsAttributeSet, theme));
        }
        throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
    }

    /* JADX INFO: renamed from: b */
    static ComplexColorCompat m26970b(int i3) {
        return new ComplexColorCompat(null, null, i3);
    }

    /* JADX INFO: renamed from: c */
    static ComplexColorCompat m26971c(ColorStateList colorStateList) {
        return new ComplexColorCompat(null, colorStateList, colorStateList.getDefaultColor());
    }

    /* JADX INFO: renamed from: d */
    static ComplexColorCompat m26972d(Shader shader) {
        return new ComplexColorCompat(shader, null, 0);
    }

    /* JADX INFO: renamed from: g */
    public static ComplexColorCompat m26973g(Resources resources, int i3, Resources.Theme theme) {
        try {
            return m26969a(resources, i3, theme);
        } catch (Exception e3) {
            Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public int m26974e() {
        return this.f35408c;
    }

    /* JADX INFO: renamed from: f */
    public Shader m26975f() {
        return this.f35406a;
    }

    /* JADX INFO: renamed from: h */
    public boolean m26976h() {
        return this.f35406a != null;
    }

    /* JADX INFO: renamed from: i */
    public boolean m26977i() {
        ColorStateList colorStateList;
        return this.f35406a == null && (colorStateList = this.f35407b) != null && colorStateList.isStateful();
    }

    /* JADX INFO: renamed from: j */
    public boolean m26978j(int[] iArr) {
        if (m26977i()) {
            ColorStateList colorStateList = this.f35407b;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.f35408c) {
                this.f35408c = colorForState;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public void m26979k(int i3) {
        this.f35408c = i3;
    }

    /* JADX INFO: renamed from: l */
    public boolean m26980l() {
        return m26976h() || this.f35408c != 0;
    }
}
