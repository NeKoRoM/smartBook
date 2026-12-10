package com.caverock.androidsvg;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class SVG {

    /* JADX INFO: renamed from: g */
    private static SVGExternalFileResolver f67742g = null;

    /* JADX INFO: renamed from: h */
    private static boolean f67743h = true;

    /* JADX INFO: renamed from: a */
    private Svg f67744a = null;

    /* JADX INFO: renamed from: b */
    private String f67745b = "";

    /* JADX INFO: renamed from: c */
    private String f67746c = "";

    /* JADX INFO: renamed from: d */
    private float f67747d = 96.0f;

    /* JADX INFO: renamed from: e */
    private CSSParser.Ruleset f67748e = new CSSParser.Ruleset();

    /* JADX INFO: renamed from: f */
    private Map f67749f = new HashMap();

    /* JADX INFO: renamed from: com.caverock.androidsvg.SVG$1 */
    /* JADX INFO: loaded from: classes14.dex */
    static /* synthetic */ class C69991 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f67750a;

        static {
            int[] iArr = new int[Unit.values().length];
            f67750a = iArr;
            try {
                iArr[Unit.px.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f67750a[Unit.em.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f67750a[Unit.ex.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f67750a[Unit.in.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f67750a[Unit.cm.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f67750a[Unit.mm.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f67750a[Unit.pt.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f67750a[Unit.pc.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f67750a[Unit.percent.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Box {

        /* JADX INFO: renamed from: a */
        float f67751a;

        /* JADX INFO: renamed from: b */
        float f67752b;

        /* JADX INFO: renamed from: c */
        float f67753c;

        /* JADX INFO: renamed from: d */
        float f67754d;

        Box(float f3, float f4, float f5, float f6) {
            this.f67751a = f3;
            this.f67752b = f4;
            this.f67753c = f5;
            this.f67754d = f6;
        }

        Box(Box box) {
            this.f67751a = box.f67751a;
            this.f67752b = box.f67752b;
            this.f67753c = box.f67753c;
            this.f67754d = box.f67754d;
        }

        /* JADX INFO: renamed from: a */
        static Box m60325a(float f3, float f4, float f5, float f6) {
            return new Box(f3, f4, f5 - f3, f6 - f4);
        }

        /* JADX INFO: renamed from: b */
        float m60326b() {
            return this.f67751a + this.f67753c;
        }

        /* JADX INFO: renamed from: c */
        float m60327c() {
            return this.f67752b + this.f67754d;
        }

        /* JADX INFO: renamed from: d */
        RectF m60328d() {
            return new RectF(this.f67751a, this.f67752b, m60326b(), m60327c());
        }

        /* JADX INFO: renamed from: e */
        void m60329e(Box box) {
            float f3 = box.f67751a;
            if (f3 < this.f67751a) {
                this.f67751a = f3;
            }
            float f4 = box.f67752b;
            if (f4 < this.f67752b) {
                this.f67752b = f4;
            }
            if (box.m60326b() > m60326b()) {
                this.f67753c = box.m60326b() - this.f67751a;
            }
            if (box.m60327c() > m60327c()) {
                this.f67754d = box.m60327c() - this.f67752b;
            }
        }

        public String toString() {
            return C14170v8.i.f104246d + this.f67751a + " " + this.f67752b + " " + this.f67753c + " " + this.f67754d + C14170v8.i.f104248e;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class CSSClipRect {

        /* JADX INFO: renamed from: a */
        Length f67755a;

        /* JADX INFO: renamed from: b */
        Length f67756b;

        /* JADX INFO: renamed from: c */
        Length f67757c;

        /* JADX INFO: renamed from: d */
        Length f67758d;

        CSSClipRect(Length length, Length length2, Length length3, Length length4) {
            this.f67755a = length;
            this.f67756b = length2;
            this.f67757c = length3;
            this.f67758d = length4;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static class Circle extends GraphicsElement {

        /* JADX INFO: renamed from: o */
        Length f67759o;

        /* JADX INFO: renamed from: p */
        Length f67760p;

        /* JADX INFO: renamed from: q */
        Length f67761q;

        Circle() {
        }

        @Override // com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "circle";
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static class ClipPath extends Group implements NotDirectlyRendered {

        /* JADX INFO: renamed from: p */
        Boolean f67762p;

        ClipPath() {
        }

        @Override // com.caverock.androidsvg.SVG.Group, com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "clipPath";
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class Colour extends SvgPaint {

        /* JADX INFO: renamed from: c */
        static final Colour f67763c = new Colour(-16777216);

        /* JADX INFO: renamed from: d */
        static final Colour f67764d = new Colour(0);

        /* JADX INFO: renamed from: b */
        int f67765b;

        Colour(int i3) {
            this.f67765b = i3;
        }

        public String toString() {
            return String.format("#%08x", Integer.valueOf(this.f67765b));
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static class CurrentColor extends SvgPaint {

        /* JADX INFO: renamed from: b */
        private static CurrentColor f67766b = new CurrentColor();

        private CurrentColor() {
        }

        /* JADX INFO: renamed from: a */
        static CurrentColor m60331a() {
            return f67766b;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static class Defs extends Group implements NotDirectlyRendered {
        Defs() {
        }

        @Override // com.caverock.androidsvg.SVG.Group, com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "defs";
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static class Ellipse extends GraphicsElement {

        /* JADX INFO: renamed from: o */
        Length f67767o;

        /* JADX INFO: renamed from: p */
        Length f67768p;

        /* JADX INFO: renamed from: q */
        Length f67769q;

        /* JADX INFO: renamed from: r */
        Length f67770r;

        Ellipse() {
        }

        @Override // com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "ellipse";
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static abstract class GradientElement extends SvgElementBase implements SvgContainer {

        /* JADX INFO: renamed from: h */
        List f67771h = new ArrayList();

        /* JADX INFO: renamed from: i */
        Boolean f67772i;

        /* JADX INFO: renamed from: j */
        Matrix f67773j;

        /* JADX INFO: renamed from: k */
        GradientSpread f67774k;

        /* JADX INFO: renamed from: l */
        String f67775l;

        GradientElement() {
        }

        @Override // com.caverock.androidsvg.SVG.SvgContainer
        /* JADX INFO: renamed from: a */
        public List mo60332a() {
            return this.f67771h;
        }

        @Override // com.caverock.androidsvg.SVG.SvgContainer
        /* JADX INFO: renamed from: i */
        public void mo60333i(SvgObject svgObject) throws SVGParseException {
            if (svgObject instanceof Stop) {
                this.f67771h.add(svgObject);
                return;
            }
            throw new SVGParseException("Gradient elements cannot contain " + svgObject + " elements.");
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    enum GradientSpread {
        pad,
        reflect,
        repeat
    }

    /* JADX INFO: loaded from: classes14.dex */
    static abstract class GraphicsElement extends SvgConditionalElement implements HasTransform {

        /* JADX INFO: renamed from: n */
        Matrix f67780n;

        GraphicsElement() {
        }

        @Override // com.caverock.androidsvg.SVG.HasTransform
        /* JADX INFO: renamed from: l */
        public void mo60334l(Matrix matrix) {
            this.f67780n = matrix;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class Group extends SvgConditionalContainer implements HasTransform {

        /* JADX INFO: renamed from: o */
        Matrix f67781o;

        Group() {
        }

        @Override // com.caverock.androidsvg.SVG.HasTransform
        /* JADX INFO: renamed from: l */
        public void mo60334l(Matrix matrix) {
            this.f67781o = matrix;
        }

        @Override // com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "group";
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    interface HasTransform {
        /* JADX INFO: renamed from: l */
        void mo60334l(Matrix matrix);
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class Image extends SvgPreserveAspectRatioContainer implements HasTransform {

        /* JADX INFO: renamed from: p */
        String f67782p;

        /* JADX INFO: renamed from: q */
        Length f67783q;

        /* JADX INFO: renamed from: r */
        Length f67784r;

        /* JADX INFO: renamed from: s */
        Length f67785s;

        /* JADX INFO: renamed from: t */
        Length f67786t;

        /* JADX INFO: renamed from: u */
        Matrix f67787u;

        Image() {
        }

        @Override // com.caverock.androidsvg.SVG.HasTransform
        /* JADX INFO: renamed from: l */
        public void mo60334l(Matrix matrix) {
            this.f67787u = matrix;
        }

        @Override // com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "image";
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static class Length implements Cloneable {

        /* JADX INFO: renamed from: b */
        float f67788b;

        /* JADX INFO: renamed from: c */
        Unit f67789c;

        Length(float f3) {
            this.f67788b = f3;
            this.f67789c = Unit.px;
        }

        Length(float f3, Unit unit) {
            this.f67788b = f3;
            this.f67789c = unit;
        }

        /* JADX INFO: renamed from: a */
        float m60335a() {
            return this.f67788b;
        }

        /* JADX INFO: renamed from: b */
        float m60336b(float f3) {
            int i3 = C69991.f67750a[this.f67789c.ordinal()];
            if (i3 == 1) {
                return this.f67788b;
            }
            switch (i3) {
                case 4:
                    return this.f67788b * f3;
                case 5:
                    return (this.f67788b * f3) / 2.54f;
                case 6:
                    return (this.f67788b * f3) / 25.4f;
                case 7:
                    return (this.f67788b * f3) / 72.0f;
                case 8:
                    return (this.f67788b * f3) / 6.0f;
                default:
                    return this.f67788b;
            }
        }

        /* JADX INFO: renamed from: c */
        float m60337c(SVGAndroidRenderer sVGAndroidRenderer) {
            if (this.f67789c != Unit.percent) {
                return m60339e(sVGAndroidRenderer);
            }
            Box boxM60469S = sVGAndroidRenderer.m60469S();
            if (boxM60469S == null) {
                return this.f67788b;
            }
            float f3 = boxM60469S.f67753c;
            float f4 = boxM60469S.f67754d;
            if (f3 == f4) {
                return (this.f67788b * f3) / 100.0f;
            }
            return (this.f67788b * ((float) (Math.sqrt((f3 * f3) + (f4 * f4)) / 1.414213562373095d))) / 100.0f;
        }

        /* JADX INFO: renamed from: d */
        float m60338d(SVGAndroidRenderer sVGAndroidRenderer, float f3) {
            return this.f67789c == Unit.percent ? (this.f67788b * f3) / 100.0f : m60339e(sVGAndroidRenderer);
        }

        /* JADX INFO: renamed from: e */
        float m60339e(SVGAndroidRenderer sVGAndroidRenderer) {
            switch (C69991.f67750a[this.f67789c.ordinal()]) {
                case 1:
                    return this.f67788b;
                case 2:
                    return this.f67788b * sVGAndroidRenderer.m60467Q();
                case 3:
                    return this.f67788b * sVGAndroidRenderer.m60468R();
                case 4:
                    return this.f67788b * sVGAndroidRenderer.m60470T();
                case 5:
                    return (this.f67788b * sVGAndroidRenderer.m60470T()) / 2.54f;
                case 6:
                    return (this.f67788b * sVGAndroidRenderer.m60470T()) / 25.4f;
                case 7:
                    return (this.f67788b * sVGAndroidRenderer.m60470T()) / 72.0f;
                case 8:
                    return (this.f67788b * sVGAndroidRenderer.m60470T()) / 6.0f;
                case 9:
                    Box boxM60469S = sVGAndroidRenderer.m60469S();
                    return boxM60469S == null ? this.f67788b : (this.f67788b * boxM60469S.f67753c) / 100.0f;
                default:
                    return this.f67788b;
            }
        }

        /* JADX INFO: renamed from: f */
        float m60340f(SVGAndroidRenderer sVGAndroidRenderer) {
            if (this.f67789c != Unit.percent) {
                return m60339e(sVGAndroidRenderer);
            }
            Box boxM60469S = sVGAndroidRenderer.m60469S();
            return boxM60469S == null ? this.f67788b : (this.f67788b * boxM60469S.f67754d) / 100.0f;
        }

        /* JADX INFO: renamed from: h */
        boolean m60341h() {
            return this.f67788b < 0.0f;
        }

        /* JADX INFO: renamed from: i */
        boolean m60342i() {
            return this.f67788b == 0.0f;
        }

        public String toString() {
            return String.valueOf(this.f67788b) + this.f67789c;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static class Line extends GraphicsElement {

        /* JADX INFO: renamed from: o */
        Length f67790o;

        /* JADX INFO: renamed from: p */
        Length f67791p;

        /* JADX INFO: renamed from: q */
        Length f67792q;

        /* JADX INFO: renamed from: r */
        Length f67793r;

        Line() {
        }

        @Override // com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "line";
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static class Marker extends SvgViewBoxContainer implements NotDirectlyRendered {

        /* JADX INFO: renamed from: q */
        boolean f67794q;

        /* JADX INFO: renamed from: r */
        Length f67795r;

        /* JADX INFO: renamed from: s */
        Length f67796s;

        /* JADX INFO: renamed from: t */
        Length f67797t;

        /* JADX INFO: renamed from: u */
        Length f67798u;

        /* JADX INFO: renamed from: v */
        Float f67799v;

        Marker() {
        }

        @Override // com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "marker";
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class Mask extends SvgConditionalContainer implements NotDirectlyRendered {

        /* JADX INFO: renamed from: o */
        Boolean f67800o;

        /* JADX INFO: renamed from: p */
        Boolean f67801p;

        /* JADX INFO: renamed from: q */
        Length f67802q;

        /* JADX INFO: renamed from: r */
        Length f67803r;

        /* JADX INFO: renamed from: s */
        Length f67804s;

        /* JADX INFO: renamed from: t */
        Length f67805t;

        Mask() {
        }

        @Override // com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "mask";
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    interface NotDirectlyRendered {
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class PaintReference extends SvgPaint {

        /* JADX INFO: renamed from: b */
        String f67806b;

        /* JADX INFO: renamed from: c */
        SvgPaint f67807c;

        PaintReference(String str, SvgPaint svgPaint) {
            this.f67806b = str;
            this.f67807c = svgPaint;
        }

        public String toString() {
            return this.f67806b + " " + this.f67807c;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static class Path extends GraphicsElement {

        /* JADX INFO: renamed from: o */
        PathDefinition f67808o;

        /* JADX INFO: renamed from: p */
        Float f67809p;

        Path() {
        }

        @Override // com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "path";
        }
    }

    static class PathDefinition implements PathInterface {

        /* JADX INFO: renamed from: b */
        private int f67811b = 0;

        /* JADX INFO: renamed from: d */
        private int f67813d = 0;

        /* JADX INFO: renamed from: a */
        private byte[] f67810a = new byte[8];

        /* JADX INFO: renamed from: c */
        private float[] f67812c = new float[16];

        PathDefinition() {
        }

        /* JADX INFO: renamed from: f */
        private void m60343f(byte b3) {
            int i3 = this.f67811b;
            byte[] bArr = this.f67810a;
            if (i3 == bArr.length) {
                byte[] bArr2 = new byte[bArr.length * 2];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                this.f67810a = bArr2;
            }
            byte[] bArr3 = this.f67810a;
            int i4 = this.f67811b;
            this.f67811b = i4 + 1;
            bArr3[i4] = b3;
        }

        /* JADX INFO: renamed from: g */
        private void m60344g(int i3) {
            float[] fArr = this.f67812c;
            if (fArr.length < this.f67813d + i3) {
                float[] fArr2 = new float[fArr.length * 2];
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                this.f67812c = fArr2;
            }
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        /* JADX INFO: renamed from: a */
        public void mo60345a(float f3, float f4) {
            m60343f((byte) 0);
            m60344g(2);
            float[] fArr = this.f67812c;
            int i3 = this.f67813d;
            int i4 = i3 + 1;
            this.f67813d = i4;
            fArr[i3] = f3;
            this.f67813d = i3 + 2;
            fArr[i4] = f4;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        /* JADX INFO: renamed from: b */
        public void mo60346b(float f3, float f4) {
            m60343f((byte) 1);
            m60344g(2);
            float[] fArr = this.f67812c;
            int i3 = this.f67813d;
            int i4 = i3 + 1;
            this.f67813d = i4;
            fArr[i3] = f3;
            this.f67813d = i3 + 2;
            fArr[i4] = f4;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        /* JADX INFO: renamed from: c */
        public void mo60347c(float f3, float f4, float f5, float f6, float f7, float f8) {
            m60343f((byte) 2);
            m60344g(6);
            float[] fArr = this.f67812c;
            int i3 = this.f67813d;
            int i4 = i3 + 1;
            this.f67813d = i4;
            fArr[i3] = f3;
            int i5 = i3 + 2;
            this.f67813d = i5;
            fArr[i4] = f4;
            int i6 = i3 + 3;
            this.f67813d = i6;
            fArr[i5] = f5;
            int i7 = i3 + 4;
            this.f67813d = i7;
            fArr[i6] = f6;
            int i8 = i3 + 5;
            this.f67813d = i8;
            fArr[i7] = f7;
            this.f67813d = i3 + 6;
            fArr[i8] = f8;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public void close() {
            m60343f((byte) 8);
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        /* JADX INFO: renamed from: d */
        public void mo60348d(float f3, float f4, float f5, float f6) {
            m60343f((byte) 3);
            m60344g(4);
            float[] fArr = this.f67812c;
            int i3 = this.f67813d;
            int i4 = i3 + 1;
            this.f67813d = i4;
            fArr[i3] = f3;
            int i5 = i3 + 2;
            this.f67813d = i5;
            fArr[i4] = f4;
            int i6 = i3 + 3;
            this.f67813d = i6;
            fArr[i5] = f5;
            this.f67813d = i3 + 4;
            fArr[i6] = f6;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        /* JADX INFO: renamed from: e */
        public void mo60349e(float f3, float f4, float f5, boolean z2, boolean z3, float f6, float f7) {
            m60343f((byte) ((z2 ? 2 : 0) | 4 | (z3 ? 1 : 0)));
            m60344g(5);
            float[] fArr = this.f67812c;
            int i3 = this.f67813d;
            int i4 = i3 + 1;
            this.f67813d = i4;
            fArr[i3] = f3;
            int i5 = i3 + 2;
            this.f67813d = i5;
            fArr[i4] = f4;
            int i6 = i3 + 3;
            this.f67813d = i6;
            fArr[i5] = f5;
            int i7 = i3 + 4;
            this.f67813d = i7;
            fArr[i6] = f6;
            this.f67813d = i3 + 5;
            fArr[i7] = f7;
        }

        /* JADX INFO: renamed from: h */
        void m60350h(PathInterface pathInterface) {
            int i3 = 0;
            for (int i4 = 0; i4 < this.f67811b; i4++) {
                byte b3 = this.f67810a[i4];
                if (b3 == 0) {
                    float[] fArr = this.f67812c;
                    int i5 = i3 + 1;
                    float f3 = fArr[i3];
                    i3 += 2;
                    pathInterface.mo60345a(f3, fArr[i5]);
                } else if (b3 == 1) {
                    float[] fArr2 = this.f67812c;
                    int i6 = i3 + 1;
                    float f4 = fArr2[i3];
                    i3 += 2;
                    pathInterface.mo60346b(f4, fArr2[i6]);
                } else if (b3 == 2) {
                    float[] fArr3 = this.f67812c;
                    float f5 = fArr3[i3];
                    float f6 = fArr3[i3 + 1];
                    float f7 = fArr3[i3 + 2];
                    float f8 = fArr3[i3 + 3];
                    int i7 = i3 + 5;
                    float f9 = fArr3[i3 + 4];
                    i3 += 6;
                    pathInterface.mo60347c(f5, f6, f7, f8, f9, fArr3[i7]);
                } else if (b3 == 3) {
                    float[] fArr4 = this.f67812c;
                    float f10 = fArr4[i3];
                    float f11 = fArr4[i3 + 1];
                    int i8 = i3 + 3;
                    float f12 = fArr4[i3 + 2];
                    i3 += 4;
                    pathInterface.mo60348d(f10, f11, f12, fArr4[i8]);
                } else if (b3 != 8) {
                    boolean z2 = (b3 & 2) != 0;
                    boolean z3 = (b3 & 1) != 0;
                    float[] fArr5 = this.f67812c;
                    float f13 = fArr5[i3];
                    float f14 = fArr5[i3 + 1];
                    float f15 = fArr5[i3 + 2];
                    int i9 = i3 + 4;
                    float f16 = fArr5[i3 + 3];
                    i3 += 5;
                    pathInterface.mo60349e(f13, f14, f15, z2, z3, f16, fArr5[i9]);
                } else {
                    pathInterface.close();
                }
            }
        }

        /* JADX INFO: renamed from: i */
        boolean m60351i() {
            return this.f67811b == 0;
        }
    }

    interface PathInterface {
        /* JADX INFO: renamed from: a */
        void mo60345a(float f3, float f4);

        /* JADX INFO: renamed from: b */
        void mo60346b(float f3, float f4);

        /* JADX INFO: renamed from: c */
        void mo60347c(float f3, float f4, float f5, float f6, float f7, float f8);

        void close();

        /* JADX INFO: renamed from: d */
        void mo60348d(float f3, float f4, float f5, float f6);

        /* JADX INFO: renamed from: e */
        void mo60349e(float f3, float f4, float f5, boolean z2, boolean z3, float f6, float f7);
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class Pattern extends SvgViewBoxContainer implements NotDirectlyRendered {

        /* JADX INFO: renamed from: q */
        Boolean f67814q;

        /* JADX INFO: renamed from: r */
        Boolean f67815r;

        /* JADX INFO: renamed from: s */
        Matrix f67816s;

        /* JADX INFO: renamed from: t */
        Length f67817t;

        /* JADX INFO: renamed from: u */
        Length f67818u;

        /* JADX INFO: renamed from: v */
        Length f67819v;

        /* JADX INFO: renamed from: w */
        Length f67820w;

        /* JADX INFO: renamed from: x */
        String f67821x;

        Pattern() {
        }

        @Override // com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "pattern";
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static class PolyLine extends GraphicsElement {

        /* JADX INFO: renamed from: o */
        float[] f67822o;

        PolyLine() {
        }

        @Override // com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "polyline";
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Polygon extends PolyLine {
        Polygon() {
        }

        @Override // com.caverock.androidsvg.SVG.PolyLine, com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "polygon";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class Rect extends GraphicsElement {

        /* JADX INFO: renamed from: o */
        Length f67823o;

        /* JADX INFO: renamed from: p */
        Length f67824p;

        /* JADX INFO: renamed from: q */
        Length f67825q;

        /* JADX INFO: renamed from: r */
        Length f67826r;

        /* JADX INFO: renamed from: s */
        Length f67827s;

        /* JADX INFO: renamed from: t */
        Length f67828t;

        Rect() {
        }

        @Override // com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "rect";
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static class SolidColor extends SvgElementBase implements SvgContainer {
        SolidColor() {
        }

        @Override // com.caverock.androidsvg.SVG.SvgContainer
        /* JADX INFO: renamed from: a */
        public List mo60332a() {
            return Collections.emptyList();
        }

        @Override // com.caverock.androidsvg.SVG.SvgContainer
        /* JADX INFO: renamed from: i */
        public void mo60333i(SvgObject svgObject) {
        }

        @Override // com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "solidColor";
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class Stop extends SvgElementBase implements SvgContainer {

        /* JADX INFO: renamed from: h */
        Float f67829h;

        Stop() {
        }

        @Override // com.caverock.androidsvg.SVG.SvgContainer
        /* JADX INFO: renamed from: a */
        public List mo60332a() {
            return Collections.emptyList();
        }

        @Override // com.caverock.androidsvg.SVG.SvgContainer
        /* JADX INFO: renamed from: i */
        public void mo60333i(SvgObject svgObject) {
        }

        @Override // com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "stop";
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static class Style implements Cloneable {

        /* JADX INFO: renamed from: A */
        String f67830A;

        /* JADX INFO: renamed from: B */
        String f67831B;

        /* JADX INFO: renamed from: C */
        Boolean f67832C;

        /* JADX INFO: renamed from: D */
        Boolean f67833D;

        /* JADX INFO: renamed from: E */
        SvgPaint f67834E;

        /* JADX INFO: renamed from: F */
        Float f67835F;

        /* JADX INFO: renamed from: G */
        String f67836G;

        /* JADX INFO: renamed from: H */
        FillRule f67837H;

        /* JADX INFO: renamed from: I */
        String f67838I;

        /* JADX INFO: renamed from: J */
        SvgPaint f67839J;

        /* JADX INFO: renamed from: K */
        Float f67840K;

        /* JADX INFO: renamed from: L */
        SvgPaint f67841L;

        /* JADX INFO: renamed from: M */
        Float f67842M;

        /* JADX INFO: renamed from: N */
        VectorEffect f67843N;

        /* JADX INFO: renamed from: O */
        RenderQuality f67844O;

        /* JADX INFO: renamed from: b */
        long f67845b = 0;

        /* JADX INFO: renamed from: c */
        SvgPaint f67846c;

        /* JADX INFO: renamed from: d */
        FillRule f67847d;

        /* JADX INFO: renamed from: f */
        Float f67848f;

        /* JADX INFO: renamed from: g */
        SvgPaint f67849g;

        /* JADX INFO: renamed from: h */
        Float f67850h;

        /* JADX INFO: renamed from: i */
        Length f67851i;

        /* JADX INFO: renamed from: j */
        LineCap f67852j;

        /* JADX INFO: renamed from: k */
        LineJoin f67853k;

        /* JADX INFO: renamed from: l */
        Float f67854l;

        /* JADX INFO: renamed from: m */
        Length[] f67855m;

        /* JADX INFO: renamed from: n */
        Length f67856n;

        /* JADX INFO: renamed from: o */
        Float f67857o;

        /* JADX INFO: renamed from: p */
        Colour f67858p;

        /* JADX INFO: renamed from: q */
        List f67859q;

        /* JADX INFO: renamed from: r */
        Length f67860r;

        /* JADX INFO: renamed from: s */
        Integer f67861s;

        /* JADX INFO: renamed from: t */
        FontStyle f67862t;

        /* JADX INFO: renamed from: u */
        TextDecoration f67863u;

        /* JADX INFO: renamed from: v */
        TextDirection f67864v;

        /* JADX INFO: renamed from: w */
        TextAnchor f67865w;

        /* JADX INFO: renamed from: x */
        Boolean f67866x;

        /* JADX INFO: renamed from: y */
        CSSClipRect f67867y;

        /* JADX INFO: renamed from: z */
        String f67868z;

        public enum FillRule {
            NonZero,
            EvenOdd
        }

        /* JADX INFO: loaded from: classes6.dex */
        public enum FontStyle {
            Normal,
            Italic,
            Oblique
        }

        /* JADX INFO: loaded from: classes9.dex */
        public enum LineCap {
            Butt,
            Round,
            Square
        }

        /* JADX INFO: loaded from: classes14.dex */
        public enum LineJoin {
            Miter,
            Round,
            Bevel
        }

        /* JADX INFO: loaded from: classes2.dex */
        public enum RenderQuality {
            auto,
            optimizeQuality,
            optimizeSpeed
        }

        /* JADX INFO: loaded from: classes4.dex */
        public enum TextAnchor {
            Start,
            Middle,
            End
        }

        /* JADX INFO: loaded from: classes.dex */
        public enum TextDecoration {
            None,
            Underline,
            Overline,
            LineThrough,
            Blink
        }

        /* JADX INFO: loaded from: classes11.dex */
        public enum TextDirection {
            LTR,
            RTL
        }

        /* JADX INFO: loaded from: classes3.dex */
        public enum VectorEffect {
            None,
            NonScalingStroke
        }

        Style() {
        }

        /* JADX INFO: renamed from: a */
        static Style m60352a() {
            Style style = new Style();
            style.f67845b = -1L;
            Colour colour = Colour.f67763c;
            style.f67846c = colour;
            FillRule fillRule = FillRule.NonZero;
            style.f67847d = fillRule;
            Float fValueOf = Float.valueOf(1.0f);
            style.f67848f = fValueOf;
            style.f67849g = null;
            style.f67850h = fValueOf;
            style.f67851i = new Length(1.0f);
            style.f67852j = LineCap.Butt;
            style.f67853k = LineJoin.Miter;
            style.f67854l = Float.valueOf(4.0f);
            style.f67855m = null;
            style.f67856n = new Length(0.0f);
            style.f67857o = fValueOf;
            style.f67858p = colour;
            style.f67859q = null;
            style.f67860r = new Length(12.0f, Unit.pt);
            style.f67861s = Integer.valueOf(CommonGatewayClient.CODE_400);
            style.f67862t = FontStyle.Normal;
            style.f67863u = TextDecoration.None;
            style.f67864v = TextDirection.LTR;
            style.f67865w = TextAnchor.Start;
            Boolean bool = Boolean.TRUE;
            style.f67866x = bool;
            style.f67867y = null;
            style.f67868z = null;
            style.f67830A = null;
            style.f67831B = null;
            style.f67832C = bool;
            style.f67833D = bool;
            style.f67834E = colour;
            style.f67835F = fValueOf;
            style.f67836G = null;
            style.f67837H = fillRule;
            style.f67838I = null;
            style.f67839J = null;
            style.f67840K = fValueOf;
            style.f67841L = null;
            style.f67842M = fValueOf;
            style.f67843N = VectorEffect.None;
            style.f67844O = RenderQuality.auto;
            return style;
        }

        /* JADX INFO: renamed from: b */
        void m60353b(boolean z2) {
            Boolean bool = Boolean.TRUE;
            this.f67832C = bool;
            if (!z2) {
                bool = Boolean.FALSE;
            }
            this.f67866x = bool;
            this.f67867y = null;
            this.f67836G = null;
            this.f67857o = Float.valueOf(1.0f);
            this.f67834E = Colour.f67763c;
            this.f67835F = Float.valueOf(1.0f);
            this.f67838I = null;
            this.f67839J = null;
            this.f67840K = Float.valueOf(1.0f);
            this.f67841L = null;
            this.f67842M = Float.valueOf(1.0f);
            this.f67843N = VectorEffect.None;
        }

        protected Object clone() {
            Style style = (Style) super.clone();
            Length[] lengthArr = this.f67855m;
            if (lengthArr != null) {
                style.f67855m = (Length[]) lengthArr.clone();
            }
            return style;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Svg extends SvgViewBoxContainer {

        /* JADX INFO: renamed from: q */
        Length f67904q;

        /* JADX INFO: renamed from: r */
        Length f67905r;

        /* JADX INFO: renamed from: s */
        Length f67906s;

        /* JADX INFO: renamed from: t */
        Length f67907t;

        /* JADX INFO: renamed from: u */
        public String f67908u;

        Svg() {
        }

        @Override // com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "svg";
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    interface SvgConditional {
        /* JADX INFO: renamed from: b */
        String mo60354b();

        /* JADX INFO: renamed from: c */
        void mo60355c(Set set);

        /* JADX INFO: renamed from: e */
        void mo60356e(Set set);

        /* JADX INFO: renamed from: f */
        Set mo60357f();

        /* JADX INFO: renamed from: g */
        Set mo60358g();

        Set getRequiredFeatures();

        /* JADX INFO: renamed from: h */
        void mo60359h(Set set);

        /* JADX INFO: renamed from: j */
        void mo60360j(Set set);

        /* JADX INFO: renamed from: k */
        void mo60361k(String str);

        /* JADX INFO: renamed from: m */
        Set mo60362m();
    }

    /* JADX INFO: loaded from: classes.dex */
    static abstract class SvgConditionalContainer extends SvgElement implements SvgContainer, SvgConditional {

        /* JADX INFO: renamed from: i */
        List f67909i = new ArrayList();

        /* JADX INFO: renamed from: j */
        Set f67910j = null;

        /* JADX INFO: renamed from: k */
        String f67911k = null;

        /* JADX INFO: renamed from: l */
        Set f67912l = null;

        /* JADX INFO: renamed from: m */
        Set f67913m = null;

        /* JADX INFO: renamed from: n */
        Set f67914n = null;

        SvgConditionalContainer() {
        }

        @Override // com.caverock.androidsvg.SVG.SvgContainer
        /* JADX INFO: renamed from: a */
        public List mo60332a() {
            return this.f67909i;
        }

        @Override // com.caverock.androidsvg.SVG.SvgConditional
        /* JADX INFO: renamed from: b */
        public String mo60354b() {
            return this.f67911k;
        }

        @Override // com.caverock.androidsvg.SVG.SvgConditional
        /* JADX INFO: renamed from: c */
        public void mo60355c(Set set) {
            this.f67914n = set;
        }

        @Override // com.caverock.androidsvg.SVG.SvgConditional
        /* JADX INFO: renamed from: e */
        public void mo60356e(Set set) {
            this.f67912l = set;
        }

        @Override // com.caverock.androidsvg.SVG.SvgConditional
        /* JADX INFO: renamed from: f */
        public Set mo60357f() {
            return this.f67913m;
        }

        @Override // com.caverock.androidsvg.SVG.SvgConditional
        /* JADX INFO: renamed from: g */
        public Set mo60358g() {
            return null;
        }

        @Override // com.caverock.androidsvg.SVG.SvgConditional
        public Set getRequiredFeatures() {
            return this.f67910j;
        }

        @Override // com.caverock.androidsvg.SVG.SvgConditional
        /* JADX INFO: renamed from: h */
        public void mo60359h(Set set) {
            this.f67910j = set;
        }

        @Override // com.caverock.androidsvg.SVG.SvgContainer
        /* JADX INFO: renamed from: i */
        public void mo60333i(SvgObject svgObject) {
            this.f67909i.add(svgObject);
        }

        @Override // com.caverock.androidsvg.SVG.SvgConditional
        /* JADX INFO: renamed from: j */
        public void mo60360j(Set set) {
            this.f67913m = set;
        }

        @Override // com.caverock.androidsvg.SVG.SvgConditional
        /* JADX INFO: renamed from: k */
        public void mo60361k(String str) {
            this.f67911k = str;
        }

        @Override // com.caverock.androidsvg.SVG.SvgConditional
        /* JADX INFO: renamed from: m */
        public Set mo60362m() {
            return this.f67914n;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static abstract class SvgConditionalElement extends SvgElement implements SvgConditional {

        /* JADX INFO: renamed from: i */
        Set f67915i = null;

        /* JADX INFO: renamed from: j */
        String f67916j = null;

        /* JADX INFO: renamed from: k */
        Set f67917k = null;

        /* JADX INFO: renamed from: l */
        Set f67918l = null;

        /* JADX INFO: renamed from: m */
        Set f67919m = null;

        SvgConditionalElement() {
        }

        @Override // com.caverock.androidsvg.SVG.SvgConditional
        /* JADX INFO: renamed from: b */
        public String mo60354b() {
            return this.f67916j;
        }

        @Override // com.caverock.androidsvg.SVG.SvgConditional
        /* JADX INFO: renamed from: c */
        public void mo60355c(Set set) {
            this.f67919m = set;
        }

        @Override // com.caverock.androidsvg.SVG.SvgConditional
        /* JADX INFO: renamed from: e */
        public void mo60356e(Set set) {
            this.f67917k = set;
        }

        @Override // com.caverock.androidsvg.SVG.SvgConditional
        /* JADX INFO: renamed from: f */
        public Set mo60357f() {
            return this.f67918l;
        }

        @Override // com.caverock.androidsvg.SVG.SvgConditional
        /* JADX INFO: renamed from: g */
        public Set mo60358g() {
            return this.f67917k;
        }

        @Override // com.caverock.androidsvg.SVG.SvgConditional
        public Set getRequiredFeatures() {
            return this.f67915i;
        }

        @Override // com.caverock.androidsvg.SVG.SvgConditional
        /* JADX INFO: renamed from: h */
        public void mo60359h(Set set) {
            this.f67915i = set;
        }

        @Override // com.caverock.androidsvg.SVG.SvgConditional
        /* JADX INFO: renamed from: j */
        public void mo60360j(Set set) {
            this.f67918l = set;
        }

        @Override // com.caverock.androidsvg.SVG.SvgConditional
        /* JADX INFO: renamed from: k */
        public void mo60361k(String str) {
            this.f67916j = str;
        }

        @Override // com.caverock.androidsvg.SVG.SvgConditional
        /* JADX INFO: renamed from: m */
        public Set mo60362m() {
            return this.f67919m;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    interface SvgContainer {
        /* JADX INFO: renamed from: a */
        List mo60332a();

        /* JADX INFO: renamed from: i */
        void mo60333i(SvgObject svgObject);
    }

    /* JADX INFO: loaded from: classes.dex */
    static abstract class SvgElement extends SvgElementBase {

        /* JADX INFO: renamed from: h */
        Box f67920h = null;

        SvgElement() {
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static abstract class SvgElementBase extends SvgObject {

        /* JADX INFO: renamed from: c */
        String f67921c = null;

        /* JADX INFO: renamed from: d */
        Boolean f67922d = null;

        /* JADX INFO: renamed from: e */
        Style f67923e = null;

        /* JADX INFO: renamed from: f */
        Style f67924f = null;

        /* JADX INFO: renamed from: g */
        List f67925g = null;

        SvgElementBase() {
        }

        public String toString() {
            return mo60330n();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class SvgLinearGradient extends GradientElement {

        /* JADX INFO: renamed from: m */
        Length f67926m;

        /* JADX INFO: renamed from: n */
        Length f67927n;

        /* JADX INFO: renamed from: o */
        Length f67928o;

        /* JADX INFO: renamed from: p */
        Length f67929p;

        SvgLinearGradient() {
        }

        @Override // com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "linearGradient";
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class SvgObject {

        /* JADX INFO: renamed from: a */
        SVG f67930a;

        /* JADX INFO: renamed from: b */
        SvgContainer f67931b;

        SvgObject() {
        }

        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "";
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static abstract class SvgPaint implements Cloneable {
        SvgPaint() {
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static abstract class SvgPreserveAspectRatioContainer extends SvgConditionalContainer {

        /* JADX INFO: renamed from: o */
        PreserveAspectRatio f67932o = null;

        SvgPreserveAspectRatioContainer() {
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static class SvgRadialGradient extends GradientElement {

        /* JADX INFO: renamed from: m */
        Length f67933m;

        /* JADX INFO: renamed from: n */
        Length f67934n;

        /* JADX INFO: renamed from: o */
        Length f67935o;

        /* JADX INFO: renamed from: p */
        Length f67936p;

        /* JADX INFO: renamed from: q */
        Length f67937q;

        SvgRadialGradient() {
        }

        @Override // com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "radialGradient";
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static abstract class SvgViewBoxContainer extends SvgPreserveAspectRatioContainer {

        /* JADX INFO: renamed from: p */
        Box f67938p;

        SvgViewBoxContainer() {
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Switch extends Group {
        Switch() {
        }

        @Override // com.caverock.androidsvg.SVG.Group, com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "switch";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class Symbol extends SvgViewBoxContainer implements NotDirectlyRendered {
        Symbol() {
        }

        @Override // com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "symbol";
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static class TRef extends TextContainer implements TextChild {

        /* JADX INFO: renamed from: o */
        String f67939o;

        /* JADX INFO: renamed from: p */
        private TextRoot f67940p;

        TRef() {
        }

        @Override // com.caverock.androidsvg.SVG.TextChild
        /* JADX INFO: renamed from: d */
        public TextRoot mo60363d() {
            return this.f67940p;
        }

        @Override // com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "tref";
        }

        /* JADX INFO: renamed from: o */
        public void m60364o(TextRoot textRoot) {
            this.f67940p = textRoot;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static class TSpan extends TextPositionedContainer implements TextChild {

        /* JADX INFO: renamed from: s */
        private TextRoot f67941s;

        TSpan() {
        }

        @Override // com.caverock.androidsvg.SVG.TextChild
        /* JADX INFO: renamed from: d */
        public TextRoot mo60363d() {
            return this.f67941s;
        }

        @Override // com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "tspan";
        }

        /* JADX INFO: renamed from: o */
        public void m60365o(TextRoot textRoot) {
            this.f67941s = textRoot;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static class Text extends TextPositionedContainer implements TextRoot, HasTransform {

        /* JADX INFO: renamed from: s */
        Matrix f67942s;

        Text() {
        }

        @Override // com.caverock.androidsvg.SVG.HasTransform
        /* JADX INFO: renamed from: l */
        public void mo60334l(Matrix matrix) {
            this.f67942s = matrix;
        }

        @Override // com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "text";
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    interface TextChild {
        /* JADX INFO: renamed from: d */
        TextRoot mo60363d();
    }

    /* JADX INFO: loaded from: classes9.dex */
    static abstract class TextContainer extends SvgConditionalContainer {
        TextContainer() {
        }

        @Override // com.caverock.androidsvg.SVG.SvgConditionalContainer, com.caverock.androidsvg.SVG.SvgContainer
        /* JADX INFO: renamed from: i */
        public void mo60333i(SvgObject svgObject) throws SVGParseException {
            if (svgObject instanceof TextChild) {
                this.f67909i.add(svgObject);
                return;
            }
            throw new SVGParseException("Text content elements cannot contain " + svgObject + " elements.");
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static class TextPath extends TextContainer implements TextChild {

        /* JADX INFO: renamed from: o */
        String f67943o;

        /* JADX INFO: renamed from: p */
        Length f67944p;

        /* JADX INFO: renamed from: q */
        private TextRoot f67945q;

        TextPath() {
        }

        @Override // com.caverock.androidsvg.SVG.TextChild
        /* JADX INFO: renamed from: d */
        public TextRoot mo60363d() {
            return this.f67945q;
        }

        @Override // com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "textPath";
        }

        /* JADX INFO: renamed from: o */
        public void m60366o(TextRoot textRoot) {
            this.f67945q = textRoot;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static abstract class TextPositionedContainer extends TextContainer {

        /* JADX INFO: renamed from: o */
        List f67946o;

        /* JADX INFO: renamed from: p */
        List f67947p;

        /* JADX INFO: renamed from: q */
        List f67948q;

        /* JADX INFO: renamed from: r */
        List f67949r;

        TextPositionedContainer() {
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    interface TextRoot {
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class TextSequence extends SvgObject implements TextChild {

        /* JADX INFO: renamed from: c */
        String f67950c;

        /* JADX INFO: renamed from: d */
        private TextRoot f67951d;

        TextSequence(String str) {
            this.f67950c = str;
        }

        @Override // com.caverock.androidsvg.SVG.TextChild
        /* JADX INFO: renamed from: d */
        public TextRoot mo60363d() {
            return this.f67951d;
        }

        public String toString() {
            return "TextChild: '" + this.f67950c + "'";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    enum Unit {
        px,
        em,
        ex,
        in,
        cm,
        mm,
        pt,
        pc,
        percent
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class Use extends Group {

        /* JADX INFO: renamed from: p */
        String f67962p;

        /* JADX INFO: renamed from: q */
        Length f67963q;

        /* JADX INFO: renamed from: r */
        Length f67964r;

        /* JADX INFO: renamed from: s */
        Length f67965s;

        /* JADX INFO: renamed from: t */
        Length f67966t;

        Use() {
        }

        @Override // com.caverock.androidsvg.SVG.Group, com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return "use";
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class View extends SvgViewBoxContainer implements NotDirectlyRendered {
        View() {
        }

        @Override // com.caverock.androidsvg.SVG.SvgObject
        /* JADX INFO: renamed from: n */
        String mo60330n() {
            return MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW;
        }
    }

    SVG() {
    }

    /* JADX INFO: renamed from: c */
    private String m60297c(String str) {
        if (str.startsWith("\"") && str.endsWith("\"")) {
            str = str.substring(1, str.length() - 1).replace("\\\"", "\"");
        } else if (str.startsWith("'") && str.endsWith("'")) {
            str = str.substring(1, str.length() - 1).replace("\\'", "'");
        }
        return str.replace("\\\n", "").replace("\\A", "\n");
    }

    /* JADX INFO: renamed from: e */
    private Box m60298e(float f3) {
        Unit unit;
        Unit unit2;
        Unit unit3;
        Unit unit4;
        float fM60336b;
        Unit unit5;
        Svg svg = this.f67744a;
        Length length = svg.f67906s;
        Length length2 = svg.f67907t;
        if (length == null || length.m60342i() || (unit = length.f67789c) == (unit2 = Unit.percent) || unit == (unit3 = Unit.em) || unit == (unit4 = Unit.ex)) {
            return new Box(-1.0f, -1.0f, -1.0f, -1.0f);
        }
        float fM60336b2 = length.m60336b(f3);
        if (length2 == null) {
            Box box = this.f67744a.f67938p;
            fM60336b = box != null ? (box.f67754d * fM60336b2) / box.f67753c : fM60336b2;
        } else {
            if (length2.m60342i() || (unit5 = length2.f67789c) == unit2 || unit5 == unit3 || unit5 == unit4) {
                return new Box(-1.0f, -1.0f, -1.0f, -1.0f);
            }
            fM60336b = length2.m60336b(f3);
        }
        return new Box(0.0f, 0.0f, fM60336b2, fM60336b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    private SvgElementBase m60299i(SvgContainer svgContainer, String str) {
        SvgElementBase svgElementBaseM60299i;
        SvgElementBase svgElementBase = (SvgElementBase) svgContainer;
        if (str.equals(svgElementBase.f67921c)) {
            return svgElementBase;
        }
        for (Object obj : svgContainer.mo60332a()) {
            if (obj instanceof SvgElementBase) {
                SvgElementBase svgElementBase2 = (SvgElementBase) obj;
                if (str.equals(svgElementBase2.f67921c)) {
                    return svgElementBase2;
                }
                if ((obj instanceof SvgContainer) && (svgElementBaseM60299i = m60299i((SvgContainer) obj, str)) != null) {
                    return svgElementBaseM60299i;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    static SVGExternalFileResolver m60300k() {
        return f67742g;
    }

    /* JADX INFO: renamed from: l */
    public static SVG m60301l(InputStream inputStream) {
        return new SVGParser().m60605z(inputStream, f67743h);
    }

    /* JADX INFO: renamed from: m */
    public static SVG m60302m(Context context, int i3) {
        return m60303n(context.getResources(), i3);
    }

    /* JADX INFO: renamed from: n */
    public static SVG m60303n(Resources resources, int i3) {
        SVGParser sVGParser = new SVGParser();
        InputStream inputStreamOpenRawResource = resources.openRawResource(i3);
        try {
            return sVGParser.m60605z(inputStreamOpenRawResource, f67743h);
        } finally {
            try {
                inputStreamOpenRawResource.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public static SVG m60304o(String str) {
        return new SVGParser().m60605z(new ByteArrayInputStream(str.getBytes()), f67743h);
    }

    /* JADX INFO: renamed from: A */
    void m60305A(Svg svg) {
        this.f67744a = svg;
    }

    /* JADX INFO: renamed from: B */
    void m60306B(String str) {
        this.f67745b = str;
    }

    /* JADX INFO: renamed from: a */
    void m60307a(CSSParser.Ruleset ruleset) {
        this.f67748e.m60265b(ruleset);
    }

    /* JADX INFO: renamed from: b */
    void m60308b() {
        this.f67748e.m60268e(CSSParser.Source.RenderOptions);
    }

    /* JADX INFO: renamed from: d */
    List m60309d() {
        return this.f67748e.m60266c();
    }

    /* JADX INFO: renamed from: f */
    public float m60310f() {
        if (this.f67744a != null) {
            return m60298e(this.f67747d).f67754d;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    /* JADX INFO: renamed from: g */
    public RectF m60311g() {
        Svg svg = this.f67744a;
        if (svg == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        Box box = svg.f67938p;
        if (box == null) {
            return null;
        }
        return box.m60328d();
    }

    /* JADX INFO: renamed from: h */
    public float m60312h() {
        if (this.f67744a != null) {
            return m60298e(this.f67747d).f67753c;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    /* JADX INFO: renamed from: j */
    SvgElementBase m60313j(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.equals(this.f67744a.f67921c)) {
            return this.f67744a;
        }
        if (this.f67749f.containsKey(str)) {
            return (SvgElementBase) this.f67749f.get(str);
        }
        SvgElementBase svgElementBaseM60299i = m60299i(this.f67744a, str);
        this.f67749f.put(str, svgElementBaseM60299i);
        return svgElementBaseM60299i;
    }

    /* JADX INFO: renamed from: p */
    Svg m60314p() {
        return this.f67744a;
    }

    /* JADX INFO: renamed from: q */
    boolean m60315q() {
        return !this.f67748e.m60267d();
    }

    /* JADX INFO: renamed from: r */
    public void m60316r(Canvas canvas, RenderOptions renderOptions) {
        if (renderOptions == null) {
            renderOptions = new RenderOptions();
        }
        if (!renderOptions.m60295g()) {
            renderOptions.m60296h(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        }
        new SVGAndroidRenderer(canvas, this.f67747d).m60466G0(this, renderOptions);
    }

    /* JADX INFO: renamed from: s */
    public Picture m60317s() {
        return m60319u(null);
    }

    /* JADX INFO: renamed from: t */
    public Picture m60318t(int i3, int i4, RenderOptions renderOptions) {
        Picture picture = new Picture();
        Canvas canvasBeginRecording = picture.beginRecording(i3, i4);
        if (renderOptions == null || renderOptions.f67741f == null) {
            renderOptions = renderOptions == null ? new RenderOptions() : new RenderOptions(renderOptions);
            renderOptions.m60296h(0.0f, 0.0f, i3, i4);
        }
        new SVGAndroidRenderer(canvasBeginRecording, this.f67747d).m60466G0(this, renderOptions);
        picture.endRecording();
        return picture;
    }

    /* JADX INFO: renamed from: u */
    public Picture m60319u(RenderOptions renderOptions) {
        Length length;
        Box box = (renderOptions == null || !renderOptions.m60294f()) ? this.f67744a.f67938p : renderOptions.f67739d;
        if (renderOptions != null && renderOptions.m60295g()) {
            return m60318t((int) Math.ceil(renderOptions.f67741f.m60326b()), (int) Math.ceil(renderOptions.f67741f.m60327c()), renderOptions);
        }
        Svg svg = this.f67744a;
        Length length2 = svg.f67906s;
        if (length2 != null) {
            Unit unit = length2.f67789c;
            Unit unit2 = Unit.percent;
            if (unit != unit2 && (length = svg.f67907t) != null && length.f67789c != unit2) {
                return m60318t((int) Math.ceil(length2.m60336b(this.f67747d)), (int) Math.ceil(this.f67744a.f67907t.m60336b(this.f67747d)), renderOptions);
            }
        }
        if (length2 != null && box != null) {
            float fM60336b = length2.m60336b(this.f67747d);
            return m60318t((int) Math.ceil(fM60336b), (int) Math.ceil((box.f67754d * fM60336b) / box.f67753c), renderOptions);
        }
        Length length3 = svg.f67907t;
        if (length3 == null || box == null) {
            return m60318t(512, 512, renderOptions);
        }
        float fM60336b2 = length3.m60336b(this.f67747d);
        return m60318t((int) Math.ceil((box.f67753c * fM60336b2) / box.f67754d), (int) Math.ceil(fM60336b2), renderOptions);
    }

    /* JADX INFO: renamed from: v */
    SvgObject m60320v(String str) {
        if (str == null) {
            return null;
        }
        String strM60297c = m60297c(str);
        if (strM60297c.length() <= 1 || !strM60297c.startsWith("#")) {
            return null;
        }
        return m60313j(strM60297c.substring(1));
    }

    /* JADX INFO: renamed from: w */
    void m60321w(String str) {
        this.f67746c = str;
    }

    /* JADX INFO: renamed from: x */
    public void m60322x(String str) {
        Svg svg = this.f67744a;
        if (svg == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        svg.f67907t = SVGParser.m60583o0(str);
    }

    /* JADX INFO: renamed from: y */
    public void m60323y(float f3, float f4, float f5, float f6) {
        Svg svg = this.f67744a;
        if (svg == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        svg.f67938p = new Box(f3, f4, f5, f6);
    }

    /* JADX INFO: renamed from: z */
    public void m60324z(String str) {
        Svg svg = this.f67744a;
        if (svg == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        svg.f67906s = SVGParser.m60583o0(str);
    }
}
