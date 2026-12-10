package com.yandex.div.core.view2.divs.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.NinePatch;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.android.billingclient.api.BillingClient;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.R;
import com.yandex.div.core.Disposable;
import com.yandex.div.core.util.DivDataExtensionsKt;
import com.yandex.div.core.util.DivUtilKt;
import com.yandex.div.core.view2.ShadowCache;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.core.view2.divs.widgets.DivBorderDrawer.BorderParams;
import com.yandex.div.core.view2.divs.widgets.DivBorderDrawer.ShadowParams;
import com.yandex.div.internal.KLog;
import com.yandex.div.internal.core.AbstractC19027a;
import com.yandex.div.internal.core.ExpressionSubscriber;
import com.yandex.div.internal.widget.TransientViewKt;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div.logging.Severity;
import com.yandex.div2.DivBorder;
import com.yandex.div2.DivCornersRadius;
import com.yandex.div2.DivDimension;
import com.yandex.div2.DivPoint;
import com.yandex.div2.DivShadow;
import com.yandex.div2.DivStroke;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 82\u00020\u0001:\u0004TUVWB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ!\u0010\u000e\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\fJ\u001d\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b#\u0010\"J\u0015\u0010$\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b$\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R(\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010'\u001a\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0018\u0010/\u001a\u00060,R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001f\u00105\u001a\u000600R\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001f\u0010:\u001a\u000606R\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00102\u001a\u0004\b8\u00109R\u0016\u0010<\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010>R\u0016\u0010A\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010@R\u0016\u0010B\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010@R\u0016\u0010C\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010@R\u0016\u0010D\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010@R*\u0010I\u001a\u00020\u00122\u0006\u0010E\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010@\u001a\u0004\bF\u0010\u0014\"\u0004\bG\u0010HR \u0010P\u001a\b\u0012\u0004\u0012\u00020K0J8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0014\u0010S\u001a\u00020Q8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010R¨\u0006X"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/widgets/DivBorderDrawer;", "Lcom/yandex/div/internal/core/ExpressionSubscriber;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "<init>", "(Landroid/view/View;)V", "Lcom/yandex/div2/DivBorder;", "border", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "i", "(Lcom/yandex/div2/DivBorder;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "s", "h", "r", "()V", CampaignEx.JSON_KEY_AD_Q, "", "w", "()Z", "", "cornerRadius", "width", "height", "j", "(FFF)F", "u", "", "t", "(II)V", "Landroid/graphics/Canvas;", "canvas", CampaignEx.JSON_KEY_AD_K, "(Landroid/graphics/Canvas;)V", "l", "m", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/view/View;", "<set-?>", "c", "Lcom/yandex/div2/DivBorder;", "getBorder", "()Lcom/yandex/div2/DivBorder;", "Lcom/yandex/div/core/view2/divs/widgets/DivBorderDrawer$ClipParams;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/core/view2/divs/widgets/DivBorderDrawer$ClipParams;", "clipParams", "Lcom/yandex/div/core/view2/divs/widgets/DivBorderDrawer$BorderParams;", "f", "Lkotlin/Lazy;", C13832nb.f102296q, "()Lcom/yandex/div/core/view2/divs/widgets/DivBorderDrawer$BorderParams;", "borderParams", "Lcom/yandex/div/core/view2/divs/widgets/DivBorderDrawer$ShadowParams;", "g", TtmlNode.TAG_P, "()Lcom/yandex/div/core/view2/divs/widgets/DivBorderDrawer$ShadowParams;", "shadowParams", "F", "strokeWidth", "", "[F", "cornerRadii", "Z", "hasDifferentCornerRadii", "hasBorder", "hasCustomShadow", "hasShadow", "value", "getNeedClipping", "v", "(Z)V", "needClipping", "", "Lcom/yandex/div/core/Disposable;", "o", "Ljava/util/List;", "getSubscriptions", "()Ljava/util/List;", BillingClient.FeatureType.SUBSCRIPTIONS, "Landroid/util/DisplayMetrics;", "()Landroid/util/DisplayMetrics;", "displayMetrics", "BorderParams", "ClipParams", "Companion", "ShadowParams", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivBorderDrawer implements ExpressionSubscriber {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final View view;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private DivBorder border;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ClipParams clipParams;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy borderParams;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Lazy shadowParams;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private float strokeWidth;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private float[] cornerRadii;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private boolean hasDifferentCornerRadii;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private boolean hasBorder;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private boolean hasCustomShadow;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private boolean hasShadow;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private boolean needClipping;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final List subscriptions;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\u0018\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\u0014\u0010 \u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001f¨\u0006!"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/widgets/DivBorderDrawer$BorderParams;", "", "<init>", "(Lcom/yandex/div/core/view2/divs/widgets/DivBorderDrawer;)V", "", "strokeWidth", "", "borderColor", "", "e", "(FI)V", "", "radii", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "([F)V", "Landroid/graphics/Paint;", "a", "Landroid/graphics/Paint;", "()Landroid/graphics/Paint;", "paint", "Landroid/graphics/Path;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/graphics/Path;", "()Landroid/graphics/Path;", "path", "c", "F", "halfDp", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "rect", "()F", "strokeOffset", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    final class BorderParams {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Paint paint;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Path path;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final float halfDp;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final RectF rect;

        public BorderParams() {
            Paint paint = new Paint();
            this.paint = paint;
            this.path = new Path();
            this.halfDp = BaseDivViewExtensionsKt.m121329J(Double.valueOf(0.5d), DivBorderDrawer.this.m122261o());
            this.rect = new RectF();
            paint.setStyle(Paint.Style.STROKE);
            paint.setAntiAlias(true);
        }

        /* JADX INFO: renamed from: c */
        private final float m122273c() {
            return Math.min(this.halfDp, Math.max(1.0f, DivBorderDrawer.this.strokeWidth * 0.1f));
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Paint getPaint() {
            return this.paint;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Path getPath() {
            return this.path;
        }

        /* JADX INFO: renamed from: d */
        public final void m122276d(float[] radii) {
            Intrinsics.m151744j(radii, "radii");
            float fM122273c = (DivBorderDrawer.this.strokeWidth - m122273c()) / 2.0f;
            this.rect.set(fM122273c, fM122273c, DivBorderDrawer.this.view.getWidth() - fM122273c, DivBorderDrawer.this.view.getHeight() - fM122273c);
            this.path.reset();
            this.path.addRoundRect(this.rect, radii, Path.Direction.CW);
            this.path.close();
        }

        /* JADX INFO: renamed from: e */
        public final void m122277e(float strokeWidth, int borderColor) {
            this.paint.setStrokeWidth(strokeWidth + m122273c());
            this.paint.setColor(borderColor);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/widgets/DivBorderDrawer$ClipParams;", "", "<init>", "(Lcom/yandex/div/core/view2/divs/widgets/DivBorderDrawer;)V", "", "radii", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([F)V", "Landroid/graphics/Path;", "a", "Landroid/graphics/Path;", "()Landroid/graphics/Path;", "path", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "rect", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private final class ClipParams {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Path path = new Path();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final RectF rect = new RectF();

        public ClipParams() {
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Path getPath() {
            return this.path;
        }

        /* JADX INFO: renamed from: b */
        public final void m122279b(float[] radii) {
            this.rect.set(0.0f, 0.0f, DivBorderDrawer.this.view.getWidth(), DivBorderDrawer.this.view.getHeight());
            this.path.reset();
            if (radii != null) {
                this.path.addRoundRect(this.rect, (float[]) radii.clone(), Path.Direction.CW);
                this.path.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0011R\u0017\u0010\u001f\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u0017\u0010#\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b\u001c\u0010\"R$\u0010)\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010%\u001a\u0004\b\u0010\u0010&\"\u0004\b'\u0010(R\"\u0010.\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0011\u001a\u0004\b\u0013\u0010+\"\u0004\b,\u0010-R\"\u00101\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0011\u001a\u0004\b\u0016\u0010+\"\u0004\b0\u0010-¨\u00062"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/widgets/DivBorderDrawer$ShadowParams;", "", "<init>", "(Lcom/yandex/div/core/view2/divs/widgets/DivBorderDrawer;)V", "Lcom/yandex/div2/DivShadow;", "shadow", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "g", "(Lcom/yandex/div2/DivShadow;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "", "radii", "f", "([F)V", "", "a", "F", "defaultRadius", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "radius", "", "c", "I", "color", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "alpha", "Landroid/graphics/Paint;", "e", "Landroid/graphics/Paint;", "()Landroid/graphics/Paint;", "paint", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "()Landroid/graphics/Rect;", "rect", "Landroid/graphics/NinePatch;", "Landroid/graphics/NinePatch;", "()Landroid/graphics/NinePatch;", "setCachedShadow", "(Landroid/graphics/NinePatch;)V", "cachedShadow", "h", "()F", "setOffsetX", "(F)V", "offsetX", "i", "setOffsetY", "offsetY", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    final class ShadowParams {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final float defaultRadius;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private float radius;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private int color;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private float alpha;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final Paint paint;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final Rect rect;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private NinePatch cachedShadow;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private float offsetX;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private float offsetY;

        public ShadowParams() {
            float dimension = DivBorderDrawer.this.view.getContext().getResources().getDimension(R.dimen.f131601c);
            this.defaultRadius = dimension;
            this.radius = dimension;
            this.color = -16777216;
            this.alpha = 0.14f;
            this.paint = new Paint();
            this.rect = new Rect();
            this.offsetY = 0.5f;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final NinePatch getCachedShadow() {
            return this.cachedShadow;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final float getOffsetX() {
            return this.offsetX;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final float getOffsetY() {
            return this.offsetY;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Paint getPaint() {
            return this.paint;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Rect getRect() {
            return this.rect;
        }

        /* JADX INFO: renamed from: f */
        public final void m122285f(float[] radii) {
            Intrinsics.m151744j(radii, "radii");
            float f3 = 2;
            this.rect.set(0, 0, (int) (DivBorderDrawer.this.view.getWidth() + (this.radius * f3)), (int) (DivBorderDrawer.this.view.getHeight() + (this.radius * f3)));
            this.paint.setColor(this.color);
            this.paint.setAlpha((int) (this.alpha * 255));
            ShadowCache shadowCache = ShadowCache.f132700a;
            Context context = DivBorderDrawer.this.view.getContext();
            Intrinsics.m151743i(context, "view.context");
            this.cachedShadow = shadowCache.m121195e(context, radii, this.radius);
        }

        /* JADX INFO: renamed from: g */
        public final void m122286g(DivShadow shadow, ExpressionResolver resolver) {
            DivPoint divPoint;
            DivDimension divDimension;
            DivPoint divPoint2;
            DivDimension divDimension2;
            Expression expression;
            Expression expression2;
            Expression expression3;
            Intrinsics.m151744j(resolver, "resolver");
            DisplayMetrics displayMetricsM122261o = DivBorderDrawer.this.m122261o();
            this.radius = (shadow == null || (expression3 = shadow.blur) == null) ? this.defaultRadius : BaseDivViewExtensionsKt.m121329J(Long.valueOf(((Number) expression3.mo124184c(resolver)).longValue()), displayMetricsM122261o);
            this.color = (shadow == null || (expression2 = shadow.color) == null) ? -16777216 : ((Number) expression2.mo124184c(resolver)).intValue();
            this.alpha = (shadow == null || (expression = shadow.alpha) == null) ? 0.14f : (float) ((Number) expression.mo124184c(resolver)).doubleValue();
            this.offsetX = ((shadow == null || (divPoint2 = shadow.offset) == null || (divDimension2 = divPoint2.x) == null) ? BaseDivViewExtensionsKt.m121327I(Float.valueOf(0.0f), displayMetricsM122261o) : BaseDivViewExtensionsKt.m121318D0(divDimension2, displayMetricsM122261o, resolver)) - this.radius;
            this.offsetY = ((shadow == null || (divPoint = shadow.offset) == null || (divDimension = divPoint.y) == null) ? BaseDivViewExtensionsKt.m121327I(Float.valueOf(0.5f), displayMetricsM122261o) : BaseDivViewExtensionsKt.m121318D0(divDimension, displayMetricsM122261o, resolver)) - this.radius;
        }
    }

    public DivBorderDrawer(View view) {
        Intrinsics.m151744j(view, "view");
        this.view = view;
        this.clipParams = new ClipParams();
        this.borderParams = LazyKt.m150666b(new Function0<BorderParams>() { // from class: com.yandex.div.core.view2.divs.widgets.DivBorderDrawer$borderParams$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivBorderDrawer.BorderParams invoke() {
                return this.f133941g.new BorderParams();
            }
        });
        this.shadowParams = LazyKt.m150666b(new Function0<ShadowParams>() { // from class: com.yandex.div.core.view2.divs.widgets.DivBorderDrawer$shadowParams$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivBorderDrawer.ShadowParams invoke() {
                return this.f133947g.new ShadowParams();
            }
        });
        this.needClipping = true;
        this.subscriptions = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:52:0x00b8  */
    /* JADX INFO: renamed from: h */
    public final void m122257h(DivBorder border, ExpressionResolver resolver) {
        boolean z2;
        Expression expression;
        boolean z3;
        DivStroke divStroke;
        Expression expression2;
        DivStroke divStroke2;
        DisplayMetrics displayMetricsM122261o = m122261o();
        float dimension = 0.0f;
        float fM122290a = (border == null || (divStroke2 = border.stroke) == null) ? 0.0f : DivBorderDrawerKt.m122290a(divStroke2, resolver, displayMetricsM122261o);
        this.strokeWidth = fM122290a;
        boolean z4 = true;
        boolean z5 = fM122290a > 0.0f;
        this.hasBorder = z5;
        if (z5) {
            m122260n().m122277e(this.strokeWidth, (border == null || (divStroke = border.stroke) == null || (expression2 = divStroke.color) == null) ? 0 : ((Number) expression2.mo124184c(resolver)).intValue());
        }
        float[] fArrM120770d = border != null ? DivUtilKt.m120770d(border, BaseDivViewExtensionsKt.m121327I(Integer.valueOf(this.view.getWidth()), displayMetricsM122261o), BaseDivViewExtensionsKt.m121327I(Integer.valueOf(this.view.getHeight()), displayMetricsM122261o), displayMetricsM122261o, resolver) : null;
        this.cornerRadii = fArrM120770d;
        if (fArrM120770d != null) {
            float fN0 = ArraysKt.m150990n0(fArrM120770d);
            int length = fArrM120770d.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    z3 = true;
                    break;
                } else {
                    if (!Float.valueOf(fArrM120770d[i3]).equals(Float.valueOf(fN0))) {
                        z3 = false;
                        break;
                    }
                    i3++;
                }
            }
            z2 = !z3;
        } else {
            z2 = false;
        }
        this.hasDifferentCornerRadii = z2;
        boolean z6 = this.hasCustomShadow;
        boolean zBooleanValue = (border == null || (expression = border.hasShadow) == null) ? false : ((Boolean) expression.mo124184c(resolver)).booleanValue();
        this.hasShadow = zBooleanValue;
        if (zBooleanValue) {
            if ((border != null ? border.shadow : null) == null && !(this.view.getParent() instanceof DivFrameLayout)) {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        this.hasCustomShadow = z4;
        View view = this.view;
        if (this.hasShadow && !z4) {
            dimension = view.getContext().getResources().getDimension(R.dimen.f131601c);
        }
        view.setElevation(dimension);
        if (this.hasCustomShadow) {
            m122262p().m122286g(border != null ? border.shadow : null, resolver);
        }
        m122264r();
        m122263q();
        if (this.hasCustomShadow || z6) {
            Object parent = this.view.getParent();
            View view2 = parent instanceof View ? (View) parent : null;
            if (view2 != null) {
                view2.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m122258i(DivBorder border, ExpressionResolver resolver) {
        m122257h(border, resolver);
        m122265s(border, resolver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final float m122259j(float cornerRadius, float width, float height) {
        if (height <= 0.0f || width <= 0.0f) {
            return 0.0f;
        }
        float fMin = Math.min(height, width) / 2;
        if (cornerRadius > fMin) {
            KLog kLog = KLog.f135483a;
            if (kLog.m123249a(Severity.ERROR)) {
                kLog.m123250b(6, "Div", "Div corner radius is too big " + cornerRadius + " > " + fMin);
            }
        }
        return Math.min(cornerRadius, fMin);
    }

    /* JADX INFO: renamed from: n */
    private final BorderParams m122260n() {
        return (BorderParams) this.borderParams.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final DisplayMetrics m122261o() {
        DisplayMetrics displayMetrics = this.view.getResources().getDisplayMetrics();
        Intrinsics.m151743i(displayMetrics, "view.resources.displayMetrics");
        return displayMetrics;
    }

    /* JADX INFO: renamed from: p */
    private final ShadowParams m122262p() {
        return (ShadowParams) this.shadowParams.getValue();
    }

    /* JADX INFO: renamed from: q */
    private final void m122263q() {
        if (m122266w()) {
            this.view.setClipToOutline(false);
            this.view.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
            return;
        }
        float[] fArr = this.cornerRadii;
        final float fN0 = fArr != null ? ArraysKt.m150990n0(fArr) : 0.0f;
        if (fN0 == 0.0f) {
            this.view.setClipToOutline(false);
            this.view.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        } else {
            this.view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.yandex.div.core.view2.divs.widgets.DivBorderDrawer$invalidateOutline$1
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    if (view == null || outline == null) {
                        return;
                    }
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f133942a.m122259j(fN0, view.getWidth(), view.getHeight()));
                }
            });
            this.view.setClipToOutline(this.needClipping);
        }
    }

    /* JADX INFO: renamed from: r */
    private final void m122264r() {
        float[] fArr;
        float[] fArr2 = this.cornerRadii;
        if (fArr2 == null || (fArr = (float[]) fArr2.clone()) == null) {
            return;
        }
        this.clipParams.m122279b(fArr);
        float f3 = this.strokeWidth / 2.0f;
        int length = fArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            fArr[i3] = Math.max(0.0f, fArr[i3] - f3);
        }
        if (this.hasBorder) {
            m122260n().m122276d(fArr);
        }
        if (this.hasCustomShadow) {
            m122262p().m122285f(fArr);
        }
    }

    /* JADX INFO: renamed from: s */
    private final void m122265s(final DivBorder border, final ExpressionResolver resolver) {
        DivPoint divPoint;
        DivDimension divDimension;
        Expression expression;
        DivPoint divPoint2;
        DivDimension divDimension2;
        Expression expression2;
        DivPoint divPoint3;
        DivDimension divDimension3;
        Expression expression3;
        DivPoint divPoint4;
        DivDimension divDimension4;
        Expression expression4;
        Expression expression5;
        Expression expression6;
        Expression expression7;
        Expression expression8;
        Expression expression9;
        Expression expression10;
        Expression expression11;
        Expression expression12;
        Expression expression13;
        Expression expression14;
        if (border == null || DivDataExtensionsKt.m120750v(border)) {
            return;
        }
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.widgets.DivBorderDrawer$observeBorder$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122288b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                this.f133944g.m122257h(border, resolver);
                this.f133944g.view.invalidate();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122288b(obj);
                return Unit.f175455a;
            }
        };
        Expression expression15 = border.cornerRadius;
        Disposable disposableMo124186f = null;
        mo120776c(expression15 != null ? expression15.mo124186f(resolver, function1) : null);
        DivCornersRadius divCornersRadius = border.cornersRadius;
        mo120776c((divCornersRadius == null || (expression14 = divCornersRadius.topLeft) == null) ? null : expression14.mo124186f(resolver, function1));
        DivCornersRadius divCornersRadius2 = border.cornersRadius;
        mo120776c((divCornersRadius2 == null || (expression13 = divCornersRadius2.topRight) == null) ? null : expression13.mo124186f(resolver, function1));
        DivCornersRadius divCornersRadius3 = border.cornersRadius;
        mo120776c((divCornersRadius3 == null || (expression12 = divCornersRadius3.bottomRight) == null) ? null : expression12.mo124186f(resolver, function1));
        DivCornersRadius divCornersRadius4 = border.cornersRadius;
        mo120776c((divCornersRadius4 == null || (expression11 = divCornersRadius4.bottomLeft) == null) ? null : expression11.mo124186f(resolver, function1));
        mo120776c(border.hasShadow.mo124186f(resolver, function1));
        DivStroke divStroke = border.stroke;
        mo120776c((divStroke == null || (expression10 = divStroke.color) == null) ? null : expression10.mo124186f(resolver, function1));
        DivStroke divStroke2 = border.stroke;
        mo120776c((divStroke2 == null || (expression9 = divStroke2.width) == null) ? null : expression9.mo124186f(resolver, function1));
        DivStroke divStroke3 = border.stroke;
        mo120776c((divStroke3 == null || (expression8 = divStroke3.unit) == null) ? null : expression8.mo124186f(resolver, function1));
        DivShadow divShadow = border.shadow;
        mo120776c((divShadow == null || (expression7 = divShadow.alpha) == null) ? null : expression7.mo124186f(resolver, function1));
        DivShadow divShadow2 = border.shadow;
        mo120776c((divShadow2 == null || (expression6 = divShadow2.blur) == null) ? null : expression6.mo124186f(resolver, function1));
        DivShadow divShadow3 = border.shadow;
        mo120776c((divShadow3 == null || (expression5 = divShadow3.color) == null) ? null : expression5.mo124186f(resolver, function1));
        DivShadow divShadow4 = border.shadow;
        mo120776c((divShadow4 == null || (divPoint4 = divShadow4.offset) == null || (divDimension4 = divPoint4.x) == null || (expression4 = divDimension4.unit) == null) ? null : expression4.mo124186f(resolver, function1));
        DivShadow divShadow5 = border.shadow;
        mo120776c((divShadow5 == null || (divPoint3 = divShadow5.offset) == null || (divDimension3 = divPoint3.x) == null || (expression3 = divDimension3.value) == null) ? null : expression3.mo124186f(resolver, function1));
        DivShadow divShadow6 = border.shadow;
        mo120776c((divShadow6 == null || (divPoint2 = divShadow6.offset) == null || (divDimension2 = divPoint2.y) == null || (expression2 = divDimension2.unit) == null) ? null : expression2.mo124186f(resolver, function1));
        DivShadow divShadow7 = border.shadow;
        if (divShadow7 != null && (divPoint = divShadow7.offset) != null && (divDimension = divPoint.y) != null && (expression = divDimension.value) != null) {
            disposableMo124186f = expression.mo124186f(resolver, function1);
        }
        mo120776c(disposableMo124186f);
    }

    /* JADX INFO: renamed from: w */
    private final boolean m122266w() {
        return this.needClipping && (this.hasCustomShadow || (!this.hasShadow && (this.hasDifferentCornerRadii || this.hasBorder || TransientViewKt.m123777a(this.view))));
    }

    @Override // com.yandex.div.internal.core.ExpressionSubscriber
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void mo120776c(Disposable disposable) {
        AbstractC19027a.m123293a(this, disposable);
    }

    @Override // com.yandex.div.internal.core.ExpressionSubscriber
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void mo120777f() {
        AbstractC19027a.m123294b(this);
    }

    @Override // com.yandex.div.internal.core.ExpressionSubscriber
    public List getSubscriptions() {
        return this.subscriptions;
    }

    /* JADX INFO: renamed from: k */
    public final void m122267k(Canvas canvas) {
        Intrinsics.m151744j(canvas, "canvas");
        if (m122266w()) {
            canvas.clipPath(this.clipParams.getPath());
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m122268l(Canvas canvas) {
        Intrinsics.m151744j(canvas, "canvas");
        if (this.hasBorder) {
            canvas.drawPath(m122260n().getPath(), m122260n().getPaint());
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m122269m(Canvas canvas) {
        Intrinsics.m151744j(canvas, "canvas");
        if (TransientViewKt.m123778b(this.view) || !this.hasCustomShadow) {
            return;
        }
        float offsetX = m122262p().getOffsetX();
        float offsetY = m122262p().getOffsetY();
        int iSave = canvas.save();
        canvas.translate(offsetX, offsetY);
        try {
            NinePatch cachedShadow = m122262p().getCachedShadow();
            if (cachedShadow != null) {
                cachedShadow.draw(canvas, m122262p().getRect(), m122262p().getPaint());
            }
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // com.yandex.div.core.view2.Releasable
    public /* synthetic */ void release() {
        AbstractC19027a.m123295c(this);
    }

    /* JADX INFO: renamed from: t */
    public final void m122270t(int width, int height) {
        m122264r();
        m122263q();
    }

    /* JADX INFO: renamed from: u */
    public final void m122271u(DivBorder border, ExpressionResolver resolver) {
        Intrinsics.m151744j(resolver, "resolver");
        if (DivDataExtensionsKt.m120731c(border, this.border)) {
            return;
        }
        release();
        this.border = border;
        m122258i(border, resolver);
    }

    /* JADX INFO: renamed from: v */
    public final void m122272v(boolean z2) {
        if (this.needClipping == z2) {
            return;
        }
        this.needClipping = z2;
        m122263q();
        this.view.invalidate();
    }
}
