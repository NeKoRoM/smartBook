package androidx.compose.p005ui.platform;

import androidx.compose.animation.AbstractC0536a;
import androidx.compose.p005ui.graphics.CompositingStrategy;
import androidx.compose.p005ui.graphics.RenderEffect;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u0007\n\u0002\bG\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007R\u0017\u0010\u0018\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0007R\u0017\u0010\u001b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0007R\u0017\u0010\u001e\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u0007R\u0017\u0010!\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0013\u001a\u0004\b \u0010\u0007R\u0017\u0010$\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010\u0013\u001a\u0004\b#\u0010\u0007R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00100\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010'\u001a\u0004\b.\u0010)\"\u0004\b/\u0010+R\"\u00104\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010'\u001a\u0004\b2\u0010)\"\u0004\b3\u0010+R\"\u00108\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010'\u001a\u0004\b6\u0010)\"\u0004\b7\u0010+R\"\u0010<\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010'\u001a\u0004\b:\u0010)\"\u0004\b;\u0010+R\"\u0010A\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010\u0013\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010@R\"\u0010E\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010\u0013\u001a\u0004\bC\u0010\u0007\"\u0004\bD\u0010@R\"\u0010I\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010'\u001a\u0004\bG\u0010)\"\u0004\bH\u0010+R\"\u0010M\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010'\u001a\u0004\bK\u0010)\"\u0004\bL\u0010+R\"\u0010Q\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010'\u001a\u0004\bO\u0010)\"\u0004\bP\u0010+R\"\u0010U\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010'\u001a\u0004\bS\u0010)\"\u0004\bT\u0010+R\"\u0010Y\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010'\u001a\u0004\bW\u0010)\"\u0004\bX\u0010+R\"\u0010]\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010'\u001a\u0004\b[\u0010)\"\u0004\b\\\u0010+R\"\u0010d\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010h\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010_\u001a\u0004\bf\u0010a\"\u0004\bg\u0010cR\"\u0010l\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010'\u001a\u0004\bj\u0010)\"\u0004\bk\u0010+R$\u0010t\u001a\u0004\u0018\u00010m8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR(\u0010y\u001a\u00020u8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bv\u0010\u0013\u001a\u0004\bw\u0010\u0007\"\u0004\bx\u0010@\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006z"}, m150671d2 = {"Landroidx/compose/ui/platform/DeviceRenderNodeData;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "a", "J", "getUniqueId", "()J", "uniqueId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getLeft", TtmlNode.LEFT, "c", "getTop", "top", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getRight", TtmlNode.RIGHT, "e", "getBottom", "bottom", "f", "getWidth", "width", "g", "getHeight", "height", "", "h", "F", "getScaleX", "()F", "setScaleX", "(F)V", "scaleX", "i", "getScaleY", "setScaleY", "scaleY", "j", "getTranslationX", "setTranslationX", "translationX", CampaignEx.JSON_KEY_AD_K, "getTranslationY", "setTranslationY", "translationY", "l", "getElevation", "setElevation", "elevation", "m", "getAmbientShadowColor", "setAmbientShadowColor", "(I)V", "ambientShadowColor", C13832nb.f102296q, "getSpotShadowColor", "setSpotShadowColor", "spotShadowColor", "o", "getRotationZ", "setRotationZ", "rotationZ", TtmlNode.TAG_P, "getRotationX", "setRotationX", "rotationX", CampaignEx.JSON_KEY_AD_Q, "getRotationY", "setRotationY", "rotationY", "r", "getCameraDistance", "setCameraDistance", "cameraDistance", "s", "getPivotX", "setPivotX", "pivotX", "t", "getPivotY", "setPivotY", "pivotY", "u", "Z", "getClipToOutline", "()Z", "setClipToOutline", "(Z)V", "clipToOutline", "v", "getClipToBounds", "setClipToBounds", "clipToBounds", "w", "getAlpha", "setAlpha", "alpha", "Landroidx/compose/ui/graphics/RenderEffect;", "x", "Landroidx/compose/ui/graphics/RenderEffect;", "getRenderEffect", "()Landroidx/compose/ui/graphics/RenderEffect;", "setRenderEffect", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "renderEffect", "Landroidx/compose/ui/graphics/CompositingStrategy;", "y", "getCompositingStrategy--NrFUSI", "setCompositingStrategy-aDBOjCE", "compositingStrategy", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class DeviceRenderNodeData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long uniqueId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final int left;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final int top;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final int right;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final int bottom;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final int width;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final int height;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private float scaleX;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private float scaleY;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private float translationX;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private float translationY;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private float elevation;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    private int ambientShadowColor;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    private int spotShadowColor;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    private float rotationZ;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    private float rotationX;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    private float rotationY;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    private float cameraDistance;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    private float pivotX;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    private float pivotY;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    private boolean clipToOutline;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    private boolean clipToBounds;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    private float alpha;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    private RenderEffect renderEffect;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
    private int compositingStrategy;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceRenderNodeData)) {
            return false;
        }
        DeviceRenderNodeData deviceRenderNodeData = (DeviceRenderNodeData) other;
        return this.uniqueId == deviceRenderNodeData.uniqueId && this.left == deviceRenderNodeData.left && this.top == deviceRenderNodeData.top && this.right == deviceRenderNodeData.right && this.bottom == deviceRenderNodeData.bottom && this.width == deviceRenderNodeData.width && this.height == deviceRenderNodeData.height && Float.compare(this.scaleX, deviceRenderNodeData.scaleX) == 0 && Float.compare(this.scaleY, deviceRenderNodeData.scaleY) == 0 && Float.compare(this.translationX, deviceRenderNodeData.translationX) == 0 && Float.compare(this.translationY, deviceRenderNodeData.translationY) == 0 && Float.compare(this.elevation, deviceRenderNodeData.elevation) == 0 && this.ambientShadowColor == deviceRenderNodeData.ambientShadowColor && this.spotShadowColor == deviceRenderNodeData.spotShadowColor && Float.compare(this.rotationZ, deviceRenderNodeData.rotationZ) == 0 && Float.compare(this.rotationX, deviceRenderNodeData.rotationX) == 0 && Float.compare(this.rotationY, deviceRenderNodeData.rotationY) == 0 && Float.compare(this.cameraDistance, deviceRenderNodeData.cameraDistance) == 0 && Float.compare(this.pivotX, deviceRenderNodeData.pivotX) == 0 && Float.compare(this.pivotY, deviceRenderNodeData.pivotY) == 0 && this.clipToOutline == deviceRenderNodeData.clipToOutline && this.clipToBounds == deviceRenderNodeData.clipToBounds && Float.compare(this.alpha, deviceRenderNodeData.alpha) == 0 && Intrinsics.m151739e(this.renderEffect, deviceRenderNodeData.renderEffect) && CompositingStrategy.m17879f(this.compositingStrategy, deviceRenderNodeData.compositingStrategy);
    }

    public int hashCode() {
        int iM42684a = ((((((((((((((((((((((((((((((((((((((((((((AbstractC3742q.m42684a(this.uniqueId) * 31) + this.left) * 31) + this.top) * 31) + this.right) * 31) + this.bottom) * 31) + this.width) * 31) + this.height) * 31) + Float.floatToIntBits(this.scaleX)) * 31) + Float.floatToIntBits(this.scaleY)) * 31) + Float.floatToIntBits(this.translationX)) * 31) + Float.floatToIntBits(this.translationY)) * 31) + Float.floatToIntBits(this.elevation)) * 31) + this.ambientShadowColor) * 31) + this.spotShadowColor) * 31) + Float.floatToIntBits(this.rotationZ)) * 31) + Float.floatToIntBits(this.rotationX)) * 31) + Float.floatToIntBits(this.rotationY)) * 31) + Float.floatToIntBits(this.cameraDistance)) * 31) + Float.floatToIntBits(this.pivotX)) * 31) + Float.floatToIntBits(this.pivotY)) * 31) + AbstractC0536a.m3176a(this.clipToOutline)) * 31) + AbstractC0536a.m3176a(this.clipToBounds)) * 31) + Float.floatToIntBits(this.alpha)) * 31;
        RenderEffect renderEffect = this.renderEffect;
        return ((iM42684a + (renderEffect == null ? 0 : renderEffect.hashCode())) * 31) + CompositingStrategy.m17880g(this.compositingStrategy);
    }

    public String toString() {
        return "DeviceRenderNodeData(uniqueId=" + this.uniqueId + ", left=" + this.left + ", top=" + this.top + ", right=" + this.right + ", bottom=" + this.bottom + ", width=" + this.width + ", height=" + this.height + ", scaleX=" + this.scaleX + ", scaleY=" + this.scaleY + ", translationX=" + this.translationX + ", translationY=" + this.translationY + ", elevation=" + this.elevation + ", ambientShadowColor=" + this.ambientShadowColor + ", spotShadowColor=" + this.spotShadowColor + ", rotationZ=" + this.rotationZ + ", rotationX=" + this.rotationX + ", rotationY=" + this.rotationY + ", cameraDistance=" + this.cameraDistance + ", pivotX=" + this.pivotX + ", pivotY=" + this.pivotY + ", clipToOutline=" + this.clipToOutline + ", clipToBounds=" + this.clipToBounds + ", alpha=" + this.alpha + ", renderEffect=" + this.renderEffect + ", compositingStrategy=" + ((Object) CompositingStrategy.m17881h(this.compositingStrategy)) + ')';
    }
}
