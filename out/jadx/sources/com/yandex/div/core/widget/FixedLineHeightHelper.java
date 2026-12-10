package com.yandex.div.core.widget;

import android.os.Build;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.internal.widget.TextViewsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R*\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\nR\u0011\u0010\u001e\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010 \u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001b¨\u0006!"}, m150671d2 = {"Lcom/yandex/div/core/widget/FixedLineHeightHelper;", "", "Landroid/widget/TextView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "<init>", "(Landroid/widget/TextView;)V", "", "lineHeight", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)V", "i", "()V", "", "enabled", "j", "(Z)V", "h", "a", "Landroid/widget/TextView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "textPaddingTop", "c", "textPaddingBottom", "value", "g", "()I", CampaignEx.JSON_KEY_AD_K, "f", "extraPaddingTop", "e", "extraPaddingBottom", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class FixedLineHeightHelper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TextView view;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int textPaddingTop;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int textPaddingBottom;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int lineHeight;

    public FixedLineHeightHelper(TextView view) {
        Intrinsics.m151744j(view, "view");
        this.view = view;
        this.lineHeight = -1;
        view.setIncludeFontPadding(false);
    }

    /* JADX INFO: renamed from: d */
    private final void m122588d(int lineHeight) {
        if (lineHeight == -1) {
            m122589i();
            return;
        }
        int iM123773c = lineHeight - TextViewsKt.m123773c(this.view);
        if (iM123773c < 0) {
            int i3 = iM123773c / 2;
            this.textPaddingTop = i3;
            this.textPaddingBottom = iM123773c - i3;
        } else {
            int i4 = iM123773c / 2;
            this.textPaddingBottom = i4;
            this.textPaddingTop = iM123773c - i4;
        }
        this.view.setLineSpacing(lineHeight - TextViewsKt.m123772b(this.view), 1.0f);
        m122590j(false);
    }

    /* JADX INFO: renamed from: i */
    private final void m122589i() {
        this.textPaddingTop = 0;
        this.textPaddingBottom = 0;
        this.view.setLineSpacing(0.0f, 1.0f);
        m122590j(true);
    }

    /* JADX INFO: renamed from: j */
    private final void m122590j(boolean enabled) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.view.setFallbackLineSpacing(enabled);
        }
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getTextPaddingBottom() {
        return this.textPaddingBottom;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getTextPaddingTop() {
        return this.textPaddingTop;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getLineHeight() {
        return this.lineHeight;
    }

    /* JADX INFO: renamed from: h */
    public final void m122594h() {
        m122588d(this.lineHeight);
    }

    /* JADX INFO: renamed from: k */
    public final void m122595k(int i3) {
        if (this.lineHeight == i3) {
            return;
        }
        this.lineHeight = i3;
        m122588d(i3);
    }
}
