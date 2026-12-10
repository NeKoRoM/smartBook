package androidx.compose.p005ui.graphics.vector;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.ColorFilter;
import androidx.compose.p005ui.graphics.ImageBitmap;
import androidx.compose.p005ui.graphics.ImageBitmapConfig;
import androidx.compose.p005ui.graphics.drawscope.DrawContext;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u0006*\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u001e\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R(\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060'8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R/\u00106\u001a\u0004\u0018\u00010\f2\b\u0010/\u001a\u0004\u0018\u00010\f8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0018\u00108\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00107R1\u0010>\u001a\u0002092\u0006\u0010/\u001a\u0002098@@@X\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u000e\u00101\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001c\u0010A\u001a\u0002098\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010BR\u0016\u0010D\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010BR%\u0010H\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060E¢\u0006\u0002\bF8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010GR\u001a\u0010K\u001a\u00020I8@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b?\u0010J\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006L"}, m150671d2 = {"Landroidx/compose/ui/graphics/vector/VectorComponent;", "Landroidx/compose/ui/graphics/vector/VNode;", "Landroidx/compose/ui/graphics/vector/GroupComponent;", "root", "<init>", "(Landroidx/compose/ui/graphics/vector/GroupComponent;)V", "", "h", "()V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "alpha", "Landroidx/compose/ui/graphics/ColorFilter;", "colorFilter", "i", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FLandroidx/compose/ui/graphics/ColorFilter;)V", "a", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/graphics/vector/GroupComponent;", "l", "()Landroidx/compose/ui/graphics/vector/GroupComponent;", "c", "Ljava/lang/String;", "getName", TtmlNode.TAG_P, "(Ljava/lang/String;)V", "name", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "isDirty", "Landroidx/compose/ui/graphics/vector/DrawCache;", "e", "Landroidx/compose/ui/graphics/vector/DrawCache;", "cacheDrawScope", "Lkotlin/Function0;", "f", "Lkotlin/jvm/functions/Function0;", "getInvalidateCallback$ui_release", "()Lkotlin/jvm/functions/Function0;", "o", "(Lkotlin/jvm/functions/Function0;)V", "invalidateCallback", "<set-?>", "g", "Landroidx/compose/runtime/MutableState;", CampaignEx.JSON_KEY_AD_K, "()Landroidx/compose/ui/graphics/ColorFilter;", C13832nb.f102296q, "(Landroidx/compose/ui/graphics/ColorFilter;)V", "intrinsicColorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "tintFilter", "Landroidx/compose/ui/geometry/Size;", "m", "()J", CampaignEx.JSON_KEY_AD_Q, "(J)V", "viewportSize", "j", "J", "previousDrawSize", "F", "rootScaleX", "rootScaleY", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function1;", "drawVectorBlock", "Landroidx/compose/ui/graphics/ImageBitmapConfig;", "()I", "cacheBitmapConfig", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class VectorComponent extends VNode {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final GroupComponent root;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private String name;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean isDirty;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final DrawCache cacheDrawScope;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Function0 invalidateCallback;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final MutableState intrinsicColorFilter;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private ColorFilter tintFilter;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final MutableState viewportSize;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private long previousDrawSize;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private float rootScaleX;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private float rootScaleY;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Function1 drawVectorBlock;

    public VectorComponent(GroupComponent groupComponent) {
        super(null);
        this.root = groupComponent;
        groupComponent.mo18797d(new Function1<VNode, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComponent.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m18968b(VNode vNode) {
                VectorComponent.this.m18958h();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m18968b((VNode) obj);
                return Unit.f175455a;
            }
        });
        this.name = "";
        this.isDirty = true;
        this.cacheDrawScope = new DrawCache();
        this.invalidateCallback = new Function0<Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComponent$invalidateCallback$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168242invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168242invoke() {
            }
        };
        this.intrinsicColorFilter = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
        Size.Companion companion = Size.INSTANCE;
        this.viewportSize = SnapshotStateKt__SnapshotStateKt.m15856e(Size.m17531c(companion.m17543b()), null, 2, null);
        this.previousDrawSize = companion.m17542a();
        this.rootScaleX = 1.0f;
        this.rootScaleY = 1.0f;
        this.drawVectorBlock = new Function1<DrawScope, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComponent$drawVectorBlock$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m18969b(DrawScope drawScope) {
                GroupComponent root = this.f27260g.getRoot();
                VectorComponent vectorComponent = this.f27260g;
                float f3 = vectorComponent.rootScaleX;
                float f4 = vectorComponent.rootScaleY;
                long jM17474c = Offset.INSTANCE.m17474c();
                DrawContext drawContext = drawScope.getDrawContext();
                long jMo18439b = drawContext.mo18439b();
                drawContext.mo18442e().mo17556e();
                try {
                    drawContext.getTransform().mo18453e(f3, f4, jM17474c);
                    root.mo18795a(drawScope);
                } finally {
                    drawContext.mo18442e().mo17567p();
                    drawContext.mo18443f(jMo18439b);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m18969b((DrawScope) obj);
                return Unit.f175455a;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final void m18958h() {
        this.isDirty = true;
        this.invalidateCallback.invoke();
    }

    @Override // androidx.compose.p005ui.graphics.vector.VNode
    /* JADX INFO: renamed from: a */
    public void mo18795a(DrawScope drawScope) {
        m18959i(drawScope, 1.0f, null);
    }

    /* JADX INFO: renamed from: i */
    public final void m18959i(DrawScope drawScope, float f3, ColorFilter colorFilter) {
        int iM17953a = (this.root.getIsTintable() && this.root.getTintColor() != 16 && VectorKt.m19019g(m18961k()) && VectorKt.m19019g(colorFilter)) ? ImageBitmapConfig.INSTANCE.m17953a() : ImageBitmapConfig.INSTANCE.m17954b();
        if (this.isDirty || !Size.m17534f(this.previousDrawSize, drawScope.mo18415b()) || !ImageBitmapConfig.m17949i(iM17953a, m18960j())) {
            this.tintFilter = ImageBitmapConfig.m17949i(iM17953a, ImageBitmapConfig.INSTANCE.m17953a()) ? ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, this.root.getTintColor(), 0, 2, null) : null;
            this.rootScaleX = Size.m17537i(drawScope.mo18415b()) / Size.m17537i(m18963m());
            this.rootScaleY = Size.m17535g(drawScope.mo18415b()) / Size.m17535g(m18963m());
            this.cacheDrawScope.m18783b(iM17953a, IntSizeKt.m23642a((int) Math.ceil(Size.m17537i(drawScope.mo18415b())), (int) Math.ceil(Size.m17535g(drawScope.mo18415b()))), drawScope, drawScope.getLayoutDirection(), this.drawVectorBlock);
            this.isDirty = false;
            this.previousDrawSize = drawScope.mo18415b();
        }
        if (colorFilter == null) {
            colorFilter = m18961k() != null ? m18961k() : this.tintFilter;
        }
        this.cacheDrawScope.m18784c(drawScope, f3, colorFilter);
    }

    /* JADX INFO: renamed from: j */
    public final int m18960j() {
        ImageBitmap mCachedImage = this.cacheDrawScope.getMCachedImage();
        return mCachedImage != null ? mCachedImage.mo17600b() : ImageBitmapConfig.INSTANCE.m17954b();
    }

    /* JADX INFO: renamed from: k */
    public final ColorFilter m18961k() {
        return (ColorFilter) this.intrinsicColorFilter.getValue();
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final GroupComponent getRoot() {
        return this.root;
    }

    /* JADX INFO: renamed from: m */
    public final long m18963m() {
        return ((Size) this.viewportSize.getValue()).getPackedValue();
    }

    /* JADX INFO: renamed from: n */
    public final void m18964n(ColorFilter colorFilter) {
        this.intrinsicColorFilter.setValue(colorFilter);
    }

    /* JADX INFO: renamed from: o */
    public final void m18965o(Function0 function0) {
        this.invalidateCallback = function0;
    }

    /* JADX INFO: renamed from: p */
    public final void m18966p(String str) {
        this.name = str;
    }

    /* JADX INFO: renamed from: q */
    public final void m18967q(long j3) {
        this.viewportSize.setValue(Size.m17531c(j3));
    }

    public String toString() {
        String str = "Params: \tname: " + this.name + "\n\tviewportWidth: " + Size.m17537i(m18963m()) + "\n\tviewportHeight: " + Size.m17535g(m18963m()) + "\n";
        Intrinsics.m151743i(str, "StringBuilder().apply(builderAction).toString()");
        return str;
    }
}
