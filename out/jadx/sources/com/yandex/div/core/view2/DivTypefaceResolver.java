package com.yandex.div.core.view2;

import android.graphics.Typeface;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.font.DivTypefaceProvider;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div2.DivFontWeight;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0011\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0010¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/yandex/div/core/view2/DivTypefaceResolver;", "", "", "", "Lcom/yandex/div/core/font/DivTypefaceProvider;", "typefaceProviders", "defaultTypeface", "<init>", "(Ljava/util/Map;Lcom/yandex/div/core/font/DivTypefaceProvider;)V", TtmlNode.ATTR_TTS_FONT_FAMILY, "Lcom/yandex/div2/DivFontWeight;", TtmlNode.ATTR_TTS_FONT_WEIGHT, "", "fontWeightValue", "Landroid/graphics/Typeface;", "a", "(Ljava/lang/String;Lcom/yandex/div2/DivFontWeight;Ljava/lang/Long;)Landroid/graphics/Typeface;", "Ljava/util/Map;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/font/DivTypefaceProvider;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
public class DivTypefaceResolver {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Map typefaceProviders;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivTypefaceProvider defaultTypeface;

    public DivTypefaceResolver(Map typefaceProviders, DivTypefaceProvider defaultTypeface) {
        Intrinsics.m151744j(typefaceProviders, "typefaceProviders");
        Intrinsics.m151744j(defaultTypeface, "defaultTypeface");
        this.typefaceProviders = typefaceProviders;
        this.defaultTypeface = defaultTypeface;
    }

    /* JADX INFO: renamed from: a */
    public Typeface m121096a(String fontFamily, DivFontWeight fontWeight, Long fontWeightValue) {
        DivTypefaceProvider divTypefaceProvider;
        if (fontFamily == null || (divTypefaceProvider = (DivTypefaceProvider) this.typefaceProviders.get(fontFamily)) == null) {
            divTypefaceProvider = this.defaultTypeface;
        }
        return BaseDivViewExtensionsKt.m121357c0(BaseDivViewExtensionsKt.m121359d0(fontWeight, fontWeightValue), divTypefaceProvider);
    }
}
