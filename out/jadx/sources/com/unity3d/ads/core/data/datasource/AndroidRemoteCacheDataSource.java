package com.unity3d.ads.core.data.datasource;

import com.json.C13474fc;
import com.unity3d.ads.core.data.model.CacheError;
import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.model.CacheSource;
import com.unity3d.ads.core.data.model.CachedFile;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import com.unity3d.services.core.network.model.HttpResponseKt;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J+\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\rJ5\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, m150671d2 = {"Lcom/unity3d/ads/core/data/datasource/AndroidRemoteCacheDataSource;", "Lcom/unity3d/ads/core/data/datasource/CacheDataSource;", "httpClient", "Lcom/unity3d/services/core/network/core/HttpClient;", "(Lcom/unity3d/services/core/network/core/HttpClient;)V", "downloadFile", "Lcom/unity3d/services/core/network/model/HttpResponse;", "url", "", "destination", "Ljava/io/File;", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "", "(Ljava/lang/String;Ljava/io/File;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFile", "Lcom/unity3d/ads/core/data/model/CacheResult;", "cachePath", C13474fc.c.f100190b, "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setupFile", "filename", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AndroidRemoteCacheDataSource implements CacheDataSource {

    @NotNull
    private final HttpClient httpClient;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.AndroidRemoteCacheDataSource$getFile$1 */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.data.datasource.AndroidRemoteCacheDataSource", m151441f = "AndroidRemoteCacheDataSource.kt", m151442l = {26}, m151443m = "getFile")
    static final class C184681 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C184681(Continuation<? super C184681> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidRemoteCacheDataSource.this.getFile(null, null, null, null, this);
        }
    }

    public AndroidRemoteCacheDataSource(@NotNull HttpClient httpClient) {
        Intrinsics.m151744j(httpClient, "httpClient");
        this.httpClient = httpClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object downloadFile(String str, File file, Integer num, Continuation<? super HttpResponse> continuation) {
        return this.httpClient.execute(new HttpRequest(str, null, null, null, null, null, null, null, null, 0, 0, 0, 0, false, null, file, num != null ? num.intValue() : Integer.MAX_VALUE, 32766, null), continuation);
    }

    private final File setupFile(File cachePath, String filename) throws IOException {
        File file = new File(cachePath, filename);
        if (file.exists()) {
            file.delete();
            file.createNewFile();
        } else {
            file.createNewFile();
        }
        return file;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // com.unity3d.ads.core.data.datasource.CacheDataSource
    @Nullable
    public Object getFile(@NotNull File file, @NotNull String str, @Nullable String str2, @Nullable Integer num, @NotNull Continuation<? super CacheResult> continuation) throws IOException {
        C184681 c184681;
        String str3;
        File file2;
        String str4;
        Integer num2 = num;
        if (continuation instanceof C184681) {
            c184681 = (C184681) continuation;
            int i3 = c184681.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c184681.label = i3 - Integer.MIN_VALUE;
            } else {
                c184681 = new C184681(continuation);
            }
        } else {
            c184681 = new C184681(continuation);
        }
        Object obj = c184681.result;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c184681.label;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            if (str2 == null) {
                return new CacheResult.Failure(CacheError.MALFORMED_URL, CacheSource.REMOTE);
            }
            File file3 = setupFile(file, str);
            c184681.L$0 = str;
            c184681.L$1 = str2;
            c184681.L$2 = num2;
            c184681.L$3 = file3;
            c184681.label = 1;
            Object objDownloadFile = downloadFile(str2, file3, num2, c184681);
            if (objDownloadFile == objF) {
                return objF;
            }
            str3 = str2;
            file2 = file3;
            obj = objDownloadFile;
            str4 = str;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            File file4 = (File) c184681.L$3;
            num2 = (Integer) c184681.L$2;
            String str5 = (String) c184681.L$1;
            String str6 = (String) c184681.L$0;
            ResultKt.m150695b(obj);
            file2 = file4;
            str4 = str6;
            str3 = str5;
        }
        HttpResponse httpResponse = (HttpResponse) obj;
        return HttpResponseKt.isSuccessful(httpResponse) ? new CacheResult.Success(new CachedFile("", str3, str4, file2, StringsKt.m158024e1(StringsKt.m158032i1(str3, "?", null, 2, null), ".", null, 2, null), httpResponse.getContentSize(), httpResponse.getProtocol(), num2 != null ? num2.intValue() : Integer.MAX_VALUE), CacheSource.REMOTE) : new CacheResult.Failure(CacheError.NETWORK_ERROR, CacheSource.REMOTE);
    }
}
