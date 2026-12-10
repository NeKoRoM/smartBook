package com.kursx.smartbook.server.usecase;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u00002$\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0001B\t\b\u0007¢\u0006\u0004\b\u0007\u0010\bJ \u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0003H\u0096B¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/server/usecase/DownloadFileUseCase;", "Lkotlin/Function3;", "Ljava/io/File;", "", "Lkotlin/coroutines/Continuation;", "", "", "<init>", "()V", C14170v8.h.f104164b, "url", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/io/File;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DownloadFileUseCase implements Function3<File, String, Continuation<? super Boolean>, Object>, SuspendFunction {

    /* JADX INFO: renamed from: com.kursx.smartbook.server.usecase.DownloadFileUseCase$invoke$2 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.server.usecase.DownloadFileUseCase$invoke$2", m151441f = "DownloadFileUseCase.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C153562 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: l */
        int f115149l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ File f115150m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ String f115151n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C153562(File file, String str, Continuation continuation) {
            super(2, continuation);
            this.f115150m = file;
            this.f115151n = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C153562(this.f115150m, this.f115151n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C153562) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:47:0x0095 A[PHI: r4
          0x0095: PHI (r4v6 java.io.FileOutputStream) = (r4v5 java.io.FileOutputStream), (r4v8 java.io.FileOutputStream) binds: [B:46:0x0093, B:53:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v14 */
        /* JADX WARN: Type inference failed for: r7v2 */
        /* JADX WARN: Type inference failed for: r7v3 */
        /* JADX WARN: Type inference failed for: r7v4, types: [java.io.BufferedInputStream] */
        /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Boolean, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v8 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            FileOutputStream fileOutputStream;
            IntrinsicsKt.m151432f();
            if (this.f115149l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            ?? M151433a = 0;
            BufferedInputStream bufferedInputStream = null;
            BufferedInputStream bufferedInputStream2 = null;
            M151433a = 0;
            try {
                try {
                    if (!this.f115150m.exists()) {
                        File parentFile = this.f115150m.getParentFile();
                        if (parentFile != null && !parentFile.exists()) {
                            parentFile.mkdirs();
                        }
                        if (!this.f115150m.createNewFile()) {
                            throw new FileNotFoundException();
                        }
                    }
                    byte[] bArr = new byte[1024];
                    BufferedInputStream bufferedInputStream3 = new BufferedInputStream(FirebasePerfUrlConnection.openStream(new URL(this.f115151n)));
                    try {
                        fileOutputStream = new FileOutputStream(this.f115150m);
                        while (true) {
                            try {
                                int i3 = bufferedInputStream3.read(bArr, 0, 1024);
                                if (i3 == -1) {
                                    fileOutputStream.close();
                                    bufferedInputStream3.close();
                                    Boolean boolM151433a = Boxing.m151433a(true);
                                    bufferedInputStream3.close();
                                    fileOutputStream.close();
                                    return boolM151433a;
                                }
                                fileOutputStream.write(bArr, 0, i3);
                            } catch (IOException e3) {
                                e = e3;
                                bufferedInputStream = bufferedInputStream3;
                                e.printStackTrace();
                                if (bufferedInputStream != null) {
                                    bufferedInputStream.close();
                                }
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                M151433a = Boxing.m151433a(false);
                                return M151433a;
                            } catch (IllegalStateException e4) {
                                e = e4;
                                bufferedInputStream2 = bufferedInputStream3;
                                e.printStackTrace();
                                if (bufferedInputStream2 != null) {
                                    bufferedInputStream2.close();
                                }
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                M151433a = Boxing.m151433a(false);
                                return M151433a;
                            } catch (Throwable th) {
                                th = th;
                                M151433a = bufferedInputStream3;
                                if (M151433a != 0) {
                                    M151433a.close();
                                }
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                throw th;
                            }
                        }
                    } catch (IOException e5) {
                        e = e5;
                        fileOutputStream = null;
                    } catch (IllegalStateException e6) {
                        e = e6;
                        fileOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (IOException e7) {
                e = e7;
                fileOutputStream = null;
            } catch (IllegalStateException e8) {
                e = e8;
                fileOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = null;
            }
        }
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object invoke(File file, String str, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new C153562(file, str, null), continuation);
    }
}
