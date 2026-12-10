package com.kursx.smartbook.shared;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.json.C14170v8;
import com.kursx.smartbook.common.QuestionLinks;
import com.kursx.smartbook.common.RemoteConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.internal.HashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\r¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/shared/QuestionLinksImpl;", "Lcom/kursx/smartbook/common/QuestionLinks;", "Lcom/kursx/smartbook/common/RemoteConfig;", "remoteConfig", "Lkotlinx/serialization/json/Json;", "json", "<init>", "(Lcom/kursx/smartbook/common/RemoteConfig;Lkotlinx/serialization/json/Json;)V", "", C14170v8.h.f104159W, "a", "(Ljava/lang/String;)Ljava/lang/String;", "", "Ljava/util/Map;", "links", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class QuestionLinksImpl implements QuestionLinks {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Map links;

    public QuestionLinksImpl(RemoteConfig remoteConfig, Json json) {
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(json, "json");
        Map mapR = MapsKt.m151213r(TuplesKt.m150704a("translation_in_text", "https://youtube.com/shorts/E9Fm-XueIyA"), TuplesKt.m150704a("pronunciation_highlight", "https://youtube.com/shorts/YTP2snM6VeU"), TuplesKt.m150704a("auto_translation", "https://youtube.com/shorts/7QbWTof1MtE"), TuplesKt.m150704a("translation_replace", "https://youtube.com/shorts/dw0hk-N5ffw"), TuplesKt.m150704a("auto_expand_translation", "https://youtube.com/shorts/wZsJTuS7tQU"), TuplesKt.m150704a("bionic_reading", "https://bionic-reading.com"), TuplesKt.m150704a("narrator", "https://youtube.com/shorts/1fmUui_4A-o"), TuplesKt.m150704a("hide_translation_in_panel", "https://youtube.com/shorts/Xz1NtVMrJ44"), TuplesKt.m150704a("faq_auto_translation", "https://youtube.com/shorts/_DyJokZPjJM"), TuplesKt.m150704a("faq_fix_pronunciation", "https://youtube.com/shorts/vBaSMWuD6I0"));
        String strMo101051a = remoteConfig.mo101051a("question_links");
        strMo101051a = strMo101051a.length() == 0 ? JsonUtils.EMPTY_JSON : strMo101051a;
        json.getSerializersModule();
        StringSerializer stringSerializer = StringSerializer.f182747a;
        mapR.putAll((HashMap) json.mo159885d(new HashMapSerializer(stringSerializer, stringSerializer), strMo101051a));
        this.links = mapR;
    }

    @Override // com.kursx.smartbook.common.QuestionLinks
    /* JADX INFO: renamed from: a */
    public String mo101049a(String key) {
        Intrinsics.m151744j(key, "key");
        return (String) this.links.get(key);
    }
}
