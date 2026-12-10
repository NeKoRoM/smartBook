package io.ktor.http.cio;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.http.content.MultiPartData;
import io.ktor.http.content.PartData;
import io.ktor.util.InternalAPI;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: loaded from: classes10.dex */
@InternalAPI
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002J\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0082@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u0005R\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, m150671d2 = {"Lio/ktor/http/cio/CIOMultipartDataBase;", "Lio/ktor/http/content/MultiPartData;", "Lkotlinx/coroutines/CoroutineScope;", "Lio/ktor/http/content/PartData;", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/cio/MultipartEvent;", NotificationCompat.CATEGORY_EVENT, "e", "(Lio/ktor/http/cio/MultipartEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/cio/MultipartEvent$MultipartPart;", "part", "f", "(Lio/ktor/http/cio/MultipartEvent$MultipartPart;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlin/coroutines/CoroutineContext;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "", "c", "I", "formFieldLimit", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "inMemoryFileUploadLimit", "Lkotlinx/coroutines/channels/ReceiveChannel;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "events", "ktor-http-cio"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CIOMultipartDataBase implements MultiPartData, CoroutineScope {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineContext coroutineContext;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int formFieldLimit;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int inMemoryFileUploadLimit;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ReceiveChannel events;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m147309e(MultipartEvent multipartEvent, Continuation continuation) {
        CIOMultipartDataBase$eventToData$1 cIOMultipartDataBase$eventToData$1;
        if (continuation instanceof CIOMultipartDataBase$eventToData$1) {
            cIOMultipartDataBase$eventToData$1 = (CIOMultipartDataBase$eventToData$1) continuation;
            int i3 = cIOMultipartDataBase$eventToData$1.f168076o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cIOMultipartDataBase$eventToData$1.f168076o = i3 - Integer.MIN_VALUE;
            } else {
                cIOMultipartDataBase$eventToData$1 = new CIOMultipartDataBase$eventToData$1(this, continuation);
            }
        } else {
            cIOMultipartDataBase$eventToData$1 = new CIOMultipartDataBase$eventToData$1(this, continuation);
        }
        Object objM147310f = cIOMultipartDataBase$eventToData$1.f168074m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = cIOMultipartDataBase$eventToData$1.f168076o;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objM147310f);
                if (!(multipartEvent instanceof MultipartEvent.MultipartPart)) {
                    multipartEvent.mo147383a();
                    return null;
                }
                cIOMultipartDataBase$eventToData$1.f168073l = multipartEvent;
                cIOMultipartDataBase$eventToData$1.f168076o = 1;
                objM147310f = m147310f((MultipartEvent.MultipartPart) multipartEvent, cIOMultipartDataBase$eventToData$1);
                if (objM147310f == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM147310f);
            }
            return (PartData) objM147310f;
        } catch (Throwable th) {
            multipartEvent.mo147383a();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:75:0x01aa A[Catch: all -> 0x005b, LOOP:0: B:73:0x01a4->B:75:0x01aa, LOOP_END, TryCatch #5 {all -> 0x005b, blocks: (B:16:0x0056, B:79:0x01d0, B:81:0x01d8, B:73:0x01a4, B:75:0x01aa, B:76:0x01ae, B:82:0x01dc), top: B:115:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d8 A[Catch: all -> 0x005b, TryCatch #5 {all -> 0x005b, blocks: (B:16:0x0056, B:79:0x01d0, B:81:0x01d8, B:73:0x01a4, B:75:0x01aa, B:76:0x01ae, B:82:0x01dc), top: B:115:0x0056 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x01cd -> B:79:0x01d0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: f */
    public final java.lang.Object m147310f(io.ktor.http.cio.MultipartEvent.MultipartPart r17, kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instruction units count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.CIOMultipartDataBase.m147310f(io.ktor.http.cio.MultipartEvent$MultipartPart, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0050 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:27:0x0060 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0065 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0066  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x005e -> B:28:0x0061). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: g */
    public final java.lang.Object m147311g(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1 r0 = (io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1) r0
            int r1 = r0.f168104o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f168104o = r1
            goto L18
        L13:
            io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1 r0 = new io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f168102m
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f168104o
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r2 = r0.f168101l
            io.ktor.http.cio.CIOMultipartDataBase r2 = (io.ktor.http.cio.CIOMultipartDataBase) r2
            kotlin.ResultKt.m150695b(r7)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L68
            goto L61
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L38:
            java.lang.Object r2 = r0.f168101l
            io.ktor.http.cio.CIOMultipartDataBase r2 = (io.ktor.http.cio.CIOMultipartDataBase) r2
            kotlin.ResultKt.m150695b(r7)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L68
            goto L54
        L40:
            kotlin.ResultKt.m150695b(r7)
            r7 = r6
        L44:
            kotlinx.coroutines.channels.ReceiveChannel r2 = r7.events     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L68
            r0.f168101l = r7     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L68
            r0.f168104o = r4     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L68
            java.lang.Object r2 = r2.mo158816G(r0)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L68
            if (r2 != r1) goto L51
            return r1
        L51:
            r5 = r2
            r2 = r7
            r7 = r5
        L54:
            io.ktor.http.cio.MultipartEvent r7 = (io.ktor.http.cio.MultipartEvent) r7     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L68
            r0.f168101l = r2     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L68
            r0.f168104o = r3     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L68
            java.lang.Object r7 = r2.m147309e(r7, r0)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L68
            if (r7 != r1) goto L61
            return r1
        L61:
            io.ktor.http.content.PartData r7 = (io.ktor.http.content.PartData) r7     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L68
            if (r7 == 0) goto L66
            return r7
        L66:
            r7 = r2
            goto L44
        L68:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.CIOMultipartDataBase.m147311g(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x006a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0063 -> B:26:0x0066). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:28:0x006a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // io.ktor.http.content.MultiPartData
    /* JADX INFO: renamed from: a */
    public java.lang.Object mo147312a(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof io.ktor.http.cio.CIOMultipartDataBase$readPart$1
            if (r0 == 0) goto L13
            r0 = r6
            io.ktor.http.cio.CIOMultipartDataBase$readPart$1 r0 = (io.ktor.http.cio.CIOMultipartDataBase$readPart$1) r0
            int r1 = r0.f168100o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f168100o = r1
            goto L18
        L13:
            io.ktor.http.cio.CIOMultipartDataBase$readPart$1 r0 = new io.ktor.http.cio.CIOMultipartDataBase$readPart$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f168098m
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f168100o
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m150695b(r6)
            goto L5a
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            java.lang.Object r2 = r0.f168097l
            io.ktor.http.cio.CIOMultipartDataBase r2 = (io.ktor.http.cio.CIOMultipartDataBase) r2
            kotlin.ResultKt.m150695b(r6)
            goto L66
        L3c:
            kotlin.ResultKt.m150695b(r6)
            r2 = r5
        L40:
            kotlinx.coroutines.channels.ReceiveChannel r6 = r2.events
            java.lang.Object r6 = r6.mo158812C()
            java.lang.Object r6 = kotlinx.coroutines.channels.ChannelResult.m158897f(r6)
            io.ktor.http.cio.MultipartEvent r6 = (io.ktor.http.cio.MultipartEvent) r6
            if (r6 != 0) goto L5b
            r6 = 0
            r0.f168097l = r6
            r0.f168100o = r3
            java.lang.Object r6 = r2.m147311g(r0)
            if (r6 != r1) goto L5a
            return r1
        L5a:
            return r6
        L5b:
            r0.f168097l = r2
            r0.f168100o = r4
            java.lang.Object r6 = r2.m147309e(r6, r0)
            if (r6 != r1) goto L66
            return r1
        L66:
            io.ktor.http.content.PartData r6 = (io.ktor.http.content.PartData) r6
            if (r6 == 0) goto L40
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.CIOMultipartDataBase.mo147312a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }
}
