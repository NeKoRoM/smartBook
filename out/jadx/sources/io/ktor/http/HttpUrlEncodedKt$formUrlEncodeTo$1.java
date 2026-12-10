package io.ktor.http;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"Lkotlin/Pair;", "", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/Pair;)Ljava/lang/CharSequence;"}, m150672k = 3, m150673mv = {1, 7, 1})
final class HttpUrlEncodedKt$formUrlEncodeTo$1 extends Lambda implements Function1<Pair<? extends String, ? extends String>, CharSequence> {

    /* JADX INFO: renamed from: g */
    public static final HttpUrlEncodedKt$formUrlEncodeTo$1 f167969g = new HttpUrlEncodedKt$formUrlEncodeTo$1();

    HttpUrlEncodedKt$formUrlEncodeTo$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final CharSequence invoke(Pair it) throws Throwable {
        Intrinsics.m151744j(it, "it");
        String strM146852l = CodecsKt.m146852l((String) it.m150681e(), true);
        if (it.m150682f() == null) {
            return strM146852l;
        }
        return strM146852l + C13832nb.f102278T + CodecsKt.m146854n(String.valueOf(it.m150682f()));
    }
}
