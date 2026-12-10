package com.kursx.smartbook.translation.handler;

import android.content.Context;
import android.net.Uri;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.Util;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.services.UnityAdsConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/translation/handler/DeeplResponseHandler;", "Lcom/kursx/smartbook/translation/handler/TextResponseHandler;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "text", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Lcom/kursx/smartbook/shared/LanguageStorage;)V", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public class DeeplResponseHandler extends TextResponseHandler {
    @Override // com.kursx.smartbook.translation.handler.TextResponseHandler, com.kursx.smartbook.translation.handler.TranslationResponseHandler
    /* JADX INFO: renamed from: d */
    public void mo110459d(Context context, Direction direction, String text, LanguageStorage languageStorage) throws UnsupportedEncodingException {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(direction, "direction");
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        String strEncode = URLEncoder.encode(text, C16907C.UTF8_NAME);
        Util util = Util.f118038a;
        Uri uri = Uri.parse("https://www.deepl.com/translator#" + direction.getFrom() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + direction.getTo() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + strEncode);
        Intrinsics.m151743i(uri, "parse(...)");
        Util.m108585l(util, context, uri, null, 4, null);
    }
}
