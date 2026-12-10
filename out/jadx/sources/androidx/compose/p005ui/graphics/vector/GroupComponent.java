package androidx.compose.p005ui.graphics.vector;

import androidx.compose.p005ui.graphics.AndroidPath_androidKt;
import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Matrix;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.SolidColor;
import androidx.compose.p005ui.graphics.drawscope.AbstractC1483a;
import androidx.compose.p005ui.graphics.drawscope.DrawContext;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawTransform;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13467f5;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u001d\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u001d\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0001¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010 \u001a\u00020\u0006*\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u001e\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00010)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R$\u00103\u001a\u00020-2\u0006\u0010.\u001a\u00020-8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R*\u00108\u001a\u00020\t2\u0006\u0010.\u001a\u00020\t8\u0006@BX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R6\u0010A\u001a\b\u0012\u0004\u0012\u00020:092\f\u0010;\u001a\b\u0012\u0004\u0012\u00020:098\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010+\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00100R\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER0\u0010K\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010G8\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010H\u001a\u0004\b&\u0010I\"\u0004\b/\u0010JR \u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010HR*\u0010Q\u001a\u00020\"2\u0006\u0010;\u001a\u00020\"8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010M\u001a\u0004\bN\u0010$\"\u0004\bO\u0010PR*\u0010X\u001a\u00020R2\u0006\u0010;\u001a\u00020R8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR*\u0010[\u001a\u00020R2\u0006\u0010;\u001a\u00020R8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010S\u001a\u0004\bY\u0010U\"\u0004\bZ\u0010WR*\u0010^\u001a\u00020R2\u0006\u0010;\u001a\u00020R8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010S\u001a\u0004\b\\\u0010U\"\u0004\b]\u0010WR*\u0010a\u001a\u00020R2\u0006\u0010;\u001a\u00020R8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010S\u001a\u0004\b_\u0010U\"\u0004\b`\u0010WR*\u0010d\u001a\u00020R2\u0006\u0010;\u001a\u00020R8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010S\u001a\u0004\bb\u0010U\"\u0004\bc\u0010WR*\u0010g\u001a\u00020R2\u0006\u0010;\u001a\u00020R8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010S\u001a\u0004\be\u0010U\"\u0004\bf\u0010WR*\u0010j\u001a\u00020R2\u0006\u0010;\u001a\u00020R8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010S\u001a\u0004\bh\u0010U\"\u0004\bi\u0010WR\u0016\u0010k\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u00100R\u0014\u0010l\u001a\u00020-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u00102R\u0011\u0010n\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b<\u0010m\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006o"}, m150671d2 = {"Landroidx/compose/ui/graphics/vector/GroupComponent;", "Landroidx/compose/ui/graphics/vector/VNode;", "<init>", "()V", "Landroidx/compose/ui/graphics/Brush;", "brush", "", "l", "(Landroidx/compose/ui/graphics/Brush;)V", "Landroidx/compose/ui/graphics/Color;", "color", "m", "(J)V", "node", C13832nb.f102296q, "(Landroidx/compose/ui/graphics/vector/VNode;)V", CampaignEx.JSON_KEY_AD_K, "z", "A", "", "index", C13467f5.f100128o, "i", "(ILandroidx/compose/ui/graphics/vector/VNode;)V", "from", "to", "count", "o", "(III)V", TtmlNode.TAG_P, "(II)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "a", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/graphics/Matrix;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[F", "groupMatrix", "", "c", "Ljava/util/List;", "children", "", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "j", "()Z", "isTintable", "e", "J", "g", "()J", "tintColor", "", "Landroidx/compose/ui/graphics/vector/PathNode;", "value", "f", "getClipPathData", "()Ljava/util/List;", CampaignEx.JSON_KEY_AD_Q, "(Ljava/util/List;)V", "clipPathData", "isClipPathDirty", "Landroidx/compose/ui/graphics/Path;", "h", "Landroidx/compose/ui/graphics/Path;", "clipPath", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "invalidateListener", "wrappedListener", "Ljava/lang/String;", "getName", "r", "(Ljava/lang/String;)V", "name", "", "F", "getRotation", "()F", "u", "(F)V", "rotation", "getPivotX", "s", "pivotX", "getPivotY", "t", "pivotY", "getScaleX", "v", "scaleX", "getScaleY", "w", "scaleY", "getTranslationX", "x", "translationX", "getTranslationY", "y", "translationY", "isMatrixDirty", "willClipPath", "()I", "numChildren", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class GroupComponent extends VNode {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private float[] groupMatrix;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List children;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean isTintable;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private long tintColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private List clipPathData;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean isClipPathDirty;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Path clipPath;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Function1 invalidateListener;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Function1 wrappedListener;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private String name;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private float rotation;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private float pivotX;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private float pivotY;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private float scaleX;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private float scaleY;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private float translationX;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private float translationY;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private boolean isMatrixDirty;

    public GroupComponent() {
        super(null);
        this.children = new ArrayList();
        this.isTintable = true;
        this.tintColor = Color.INSTANCE.m17842f();
        this.clipPathData = VectorKt.m19017e();
        this.isClipPathDirty = true;
        this.wrappedListener = new Function1<VNode, Unit>() { // from class: androidx.compose.ui.graphics.vector.GroupComponent$wrappedListener$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m18813b(VNode vNode) {
                this.f27125g.m18793n(vNode);
                Function1 invalidateListener = this.f27125g.getInvalidateListener();
                if (invalidateListener != null) {
                    invalidateListener.invoke(vNode);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m18813b((VNode) obj);
                return Unit.f175455a;
            }
        };
        this.name = "";
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.isMatrixDirty = true;
    }

    /* JADX INFO: renamed from: A */
    private final void m18787A() {
        float[] fArrM17995c = this.groupMatrix;
        if (fArrM17995c == null) {
            fArrM17995c = Matrix.m17995c(null, 1, null);
            this.groupMatrix = fArrM17995c;
        } else {
            Matrix.m18000h(fArrM17995c);
        }
        Matrix.m18009q(fArrM17995c, this.pivotX + this.translationX, this.pivotY + this.translationY, 0.0f, 4, null);
        Matrix.m18003k(fArrM17995c, this.rotation);
        Matrix.m18004l(fArrM17995c, this.scaleX, this.scaleY, 1.0f);
        Matrix.m18009q(fArrM17995c, -this.pivotX, -this.pivotY, 0.0f, 4, null);
    }

    /* JADX INFO: renamed from: h */
    private final boolean m18789h() {
        return !this.clipPathData.isEmpty();
    }

    /* JADX INFO: renamed from: k */
    private final void m18790k() {
        this.isTintable = false;
        this.tintColor = Color.INSTANCE.m17842f();
    }

    /* JADX INFO: renamed from: l */
    private final void m18791l(Brush brush) {
        if (this.isTintable && brush != null) {
            if (brush instanceof SolidColor) {
                m18792m(((SolidColor) brush).getValue());
            } else {
                m18790k();
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private final void m18792m(long color) {
        if (this.isTintable && color != 16) {
            long j3 = this.tintColor;
            if (j3 == 16) {
                this.tintColor = color;
            } else {
                if (VectorKt.m19018f(j3, color)) {
                    return;
                }
                m18790k();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final void m18793n(VNode node) {
        if (node instanceof PathComponent) {
            PathComponent pathComponent = (PathComponent) node;
            m18791l(pathComponent.getFill());
            m18791l(pathComponent.getStroke());
        } else if (node instanceof GroupComponent) {
            GroupComponent groupComponent = (GroupComponent) node;
            if (groupComponent.isTintable && this.isTintable) {
                m18792m(groupComponent.tintColor);
            } else {
                m18790k();
            }
        }
    }

    /* JADX INFO: renamed from: z */
    private final void m18794z() {
        if (m18789h()) {
            Path pathM17686a = this.clipPath;
            if (pathM17686a == null) {
                pathM17686a = AndroidPath_androidKt.m17686a();
                this.clipPath = pathM17686a;
            }
            PathParserKt.m18950c(this.clipPathData, pathM17686a);
        }
    }

    @Override // androidx.compose.p005ui.graphics.vector.VNode
    /* JADX INFO: renamed from: a */
    public void mo18795a(DrawScope drawScope) {
        if (this.isMatrixDirty) {
            m18787A();
            this.isMatrixDirty = false;
        }
        if (this.isClipPathDirty) {
            m18794z();
            this.isClipPathDirty = false;
        }
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo18439b = drawContext.mo18439b();
        drawContext.mo18442e().mo17556e();
        try {
            DrawTransform transform = drawContext.getTransform();
            float[] fArr = this.groupMatrix;
            if (fArr != null) {
                transform.mo18451c(Matrix.m17993a(fArr).getValues());
            }
            Path path = this.clipPath;
            if (m18789h() && path != null) {
                AbstractC1483a.m18487a(transform, path, 0, 2, null);
            }
            List list = this.children;
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((VNode) list.get(i3)).mo18795a(drawScope);
            }
        } finally {
            drawContext.mo18442e().mo17567p();
            drawContext.mo18443f(jMo18439b);
        }
    }

    @Override // androidx.compose.p005ui.graphics.vector.VNode
    /* JADX INFO: renamed from: b, reason: from getter */
    public Function1 getInvalidateListener() {
        return this.invalidateListener;
    }

    @Override // androidx.compose.p005ui.graphics.vector.VNode
    /* JADX INFO: renamed from: d */
    public void mo18797d(Function1 function1) {
        this.invalidateListener = function1;
    }

    /* JADX INFO: renamed from: f */
    public final int m18798f() {
        return this.children.size();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getTintColor() {
        return this.tintColor;
    }

    /* JADX INFO: renamed from: i */
    public final void m18800i(int index, VNode instance) {
        if (index < m18798f()) {
            this.children.set(index, instance);
        } else {
            this.children.add(instance);
        }
        m18793n(instance);
        instance.mo18797d(this.wrappedListener);
        m18951c();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getIsTintable() {
        return this.isTintable;
    }

    /* JADX INFO: renamed from: o */
    public final void m18802o(int from, int to, int count) {
        int i3 = 0;
        if (from > to) {
            while (i3 < count) {
                VNode vNode = (VNode) this.children.get(from);
                this.children.remove(from);
                this.children.add(to, vNode);
                to++;
                i3++;
            }
        } else {
            while (i3 < count) {
                VNode vNode2 = (VNode) this.children.get(from);
                this.children.remove(from);
                this.children.add(to - 1, vNode2);
                i3++;
            }
        }
        m18951c();
    }

    /* JADX INFO: renamed from: p */
    public final void m18803p(int index, int count) {
        for (int i3 = 0; i3 < count; i3++) {
            if (index < this.children.size()) {
                ((VNode) this.children.get(index)).mo18797d(null);
                this.children.remove(index);
            }
        }
        m18951c();
    }

    /* JADX INFO: renamed from: q */
    public final void m18804q(List list) {
        this.clipPathData = list;
        this.isClipPathDirty = true;
        m18951c();
    }

    /* JADX INFO: renamed from: r */
    public final void m18805r(String str) {
        this.name = str;
        m18951c();
    }

    /* JADX INFO: renamed from: s */
    public final void m18806s(float f3) {
        this.pivotX = f3;
        this.isMatrixDirty = true;
        m18951c();
    }

    /* JADX INFO: renamed from: t */
    public final void m18807t(float f3) {
        this.pivotY = f3;
        this.isMatrixDirty = true;
        m18951c();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("VGroup: ");
        sb.append(this.name);
        List list = this.children;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            VNode vNode = (VNode) list.get(i3);
            sb.append("\t");
            sb.append(vNode.toString());
            sb.append("\n");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m18808u(float f3) {
        this.rotation = f3;
        this.isMatrixDirty = true;
        m18951c();
    }

    /* JADX INFO: renamed from: v */
    public final void m18809v(float f3) {
        this.scaleX = f3;
        this.isMatrixDirty = true;
        m18951c();
    }

    /* JADX INFO: renamed from: w */
    public final void m18810w(float f3) {
        this.scaleY = f3;
        this.isMatrixDirty = true;
        m18951c();
    }

    /* JADX INFO: renamed from: x */
    public final void m18811x(float f3) {
        this.translationX = f3;
        this.isMatrixDirty = true;
        m18951c();
    }

    /* JADX INFO: renamed from: y */
    public final void m18812y(float f3) {
        this.translationY = f3;
        this.isMatrixDirty = true;
        m18951c();
    }
}
