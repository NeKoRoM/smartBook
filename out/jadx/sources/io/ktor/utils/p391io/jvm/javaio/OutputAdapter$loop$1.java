package io.ktor.utils.p391io.jvm.javaio;

import kotlin.Metadata;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0013\u0010\u0003\u001a\u00020\u0002H\u0094@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0005"}, m150671d2 = {"io/ktor/utils/io/jvm/javaio/OutputAdapter$loop$1", "Lio/ktor/utils/io/jvm/javaio/BlockingAdapter;", "", "j", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class OutputAdapter$loop$1 extends BlockingAdapter {

    /* JADX INFO: renamed from: h */
    final /* synthetic */ OutputAdapter f170276h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OutputAdapter$loop$1(Job job, OutputAdapter outputAdapter) {
        super(job);
        this.f170276h = outputAdapter;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0063 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:23:0x004b, B:25:0x0063, B:28:0x0069, B:38:0x008c, B:40:0x0092, B:43:0x00a8, B:44:0x00a9, B:46:0x00ad, B:20:0x0043), top: B:61:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0068 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x008c A[Catch: all -> 0x0030, TRY_ENTER, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:23:0x004b, B:25:0x0063, B:28:0x0069, B:38:0x008c, B:40:0x0092, B:43:0x00a8, B:44:0x00a9, B:46:0x00ad, B:20:0x0043), top: B:61:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0092 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:23:0x004b, B:25:0x0063, B:28:0x0069, B:38:0x008c, B:40:0x0092, B:43:0x00a8, B:44:0x00a9, B:46:0x00ad, B:20:0x0043), top: B:61:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a8 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:23:0x004b, B:25:0x0063, B:28:0x0069, B:38:0x008c, B:40:0x0092, B:43:0x00a8, B:44:0x00a9, B:46:0x00ad, B:20:0x0043), top: B:61:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a9 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:23:0x004b, B:25:0x0063, B:28:0x0069, B:38:0x008c, B:40:0x0092, B:43:0x00a8, B:44:0x00a9, B:46:0x00ad, B:20:0x0043), top: B:61:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ad A[Catch: all -> 0x0030, TRY_LEAVE, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:23:0x004b, B:25:0x0063, B:28:0x0069, B:38:0x008c, B:40:0x0092, B:43:0x00a8, B:44:0x00a9, B:46:0x00ad, B:20:0x0043), top: B:61:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ca A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [io.ktor.utils.io.jvm.javaio.OutputAdapter$loop$1] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [io.ktor.utils.io.jvm.javaio.BlockingAdapter, io.ktor.utils.io.jvm.javaio.OutputAdapter$loop$1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [io.ktor.utils.io.jvm.javaio.BlockingAdapter, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8, types: [io.ktor.utils.io.jvm.javaio.OutputAdapter$loop$1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00a7 -> B:23:0x004b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00ab -> B:23:0x004b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00c8 -> B:23:0x004b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // io.ktor.utils.p391io.jvm.javaio.BlockingAdapter
    /* JADX INFO: renamed from: j */
    protected java.lang.Object mo149141j(kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.jvm.javaio.OutputAdapter$loop$1.mo149141j(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
