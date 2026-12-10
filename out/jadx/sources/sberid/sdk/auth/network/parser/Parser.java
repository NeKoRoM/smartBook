package sberid.sdk.auth.network.parser;

import android.util.Log;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sberid.sdk.auth.model.response.SberIDServerException;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\rJ-\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0002*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\u000e"}, m150671d2 = {"Lsberid/sdk/auth/network/parser/Parser;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Ljava/io/InputStream;", "inputStream", "Ljava/lang/Class;", "clazz", "a", "(Ljava/io/InputStream;Ljava/lang/Class;)Ljava/lang/Object;", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "objectMapper", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class Parser {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ObjectMapper objectMapper;

    /* JADX INFO: renamed from: a */
    public final Object m167382a(InputStream inputStream, Class clazz) throws SberIDServerException {
        Intrinsics.m151744j(inputStream, "inputStream");
        Intrinsics.m151744j(clazz, "clazz");
        try {
            Object objM63228M = this.objectMapper.m63228M(inputStream, clazz);
            Intrinsics.m151743i(objM63228M, "objectMapper.readValue(inputStream, clazz)");
            return objM63228M;
        } catch (Exception e3) {
            Log.e("Parser", "Response parsed failed: " + e3.getMessage());
            throw new SberIDServerException(null, e3.getMessage(), 1, null);
        }
    }
}
