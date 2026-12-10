package com.kursx.smartbook.translation.handler;

import android.content.Context;
import android.net.Uri;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.reverso.ReversoResponse;
import com.kursx.smartbook.server.reverso.ReversoTranslator;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.kursx.smartbook.translation.context.ContextItem;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/translation/handler/ReversoResponseHandler;", "Lcom/kursx/smartbook/translation/handler/WordResponseHandler;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "text", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Lcom/kursx/smartbook/shared/LanguageStorage;)V", "Lcom/kursx/smartbook/server/ServerTranslation;", "serverTranslation", "", "Lcom/kursx/smartbook/translation/context/ContextItem;", "c", "(Lcom/kursx/smartbook/server/ServerTranslation;)Ljava/util/List;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ReversoResponseHandler extends WordResponseHandler {
    @Override // com.kursx.smartbook.translation.handler.TranslationResponseHandler
    /* JADX INFO: renamed from: c */
    public List mo110458c(ServerTranslation serverTranslation) {
        Intrinsics.m151744j(serverTranslation, "serverTranslation");
        TranslationResponse translationResponseM106111b = serverTranslation.m106111b();
        Intrinsics.m151742h(translationResponseM106111b, "null cannot be cast to non-null type com.kursx.smartbook.server.reverso.ReversoResponse");
        ArrayList<ReversoResponse.Context> context = ((ReversoResponse) translationResponseM106111b).getContext();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(context, 10));
        for (ReversoResponse.Context context2 : context) {
            arrayList.add(new ContextItem(context2.getSource(), context2.getTarget(), false, 4, null));
        }
        return arrayList;
    }

    @Override // com.kursx.smartbook.translation.handler.TranslationResponseHandler
    /* JADX INFO: renamed from: d */
    public void mo110459d(Context context, Direction direction, String text, LanguageStorage languageStorage) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(direction, "direction");
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        Util util = Util.f118038a;
        Uri uri = Uri.parse(ReversoTranslator.INSTANCE.m106497d(direction, text, languageStorage));
        Intrinsics.m151743i(uri, "parse(...)");
        Util.m108585l(util, context, uri, null, 4, null);
    }
}
