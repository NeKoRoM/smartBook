package com.kursx.smartbook.entities;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/kursx/smartbook/entities/WordTranslator;", "Lcom/kursx/smartbook/entities/Translator;", "", "", "id", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "h", "i", "j", CampaignEx.JSON_KEY_AD_K, "l", "entities_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public enum WordTranslator implements Translator {
    ChatGpt("chatgpt-word"),
    GoogleWord("google-word"),
    YandexWord("yandex"),
    Reverso("reverso"),
    Oxford("oxford"),
    Gemini("gemini-word"),
    Claude("claude-word"),
    Meta("meta-word"),
    Mistral("mistral-word");


    /* JADX INFO: renamed from: n */
    private static final /* synthetic */ EnumEntries f109162n = EnumEntriesKt.m151454a(m102635a());

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String id;

    WordTranslator(String str) {
        this.id = str;
    }

    /* JADX INFO: renamed from: b */
    public static EnumEntries m102636b() {
        return f109162n;
    }

    @Override // com.kursx.smartbook.entities.Translator
    public String getId() {
        return this.id;
    }
}
