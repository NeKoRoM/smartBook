package kotlin.p400io.path;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequenceScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Ljava/nio/file/Path;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlin.io.path.PathTreeWalk$dfsIterator$1", m151441f = "PathTreeWalk.kt", m151442l = {PsExtractor.AUDIO_STREAM, 198, 211, 217}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class PathTreeWalk$dfsIterator$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Path>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f175877l;

    /* JADX INFO: renamed from: m */
    Object f175878m;

    /* JADX INFO: renamed from: n */
    Object f175879n;

    /* JADX INFO: renamed from: o */
    Object f175880o;

    /* JADX INFO: renamed from: p */
    Object f175881p;

    /* JADX INFO: renamed from: q */
    int f175882q;

    /* JADX INFO: renamed from: r */
    private /* synthetic */ Object f175883r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ PathTreeWalk f175884s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PathTreeWalk$dfsIterator$1(PathTreeWalk pathTreeWalk, Continuation continuation) {
        super(2, continuation);
        this.f175884s = pathTreeWalk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PathTreeWalk$dfsIterator$1 pathTreeWalk$dfsIterator$1 = new PathTreeWalk$dfsIterator$1(this.f175884s, continuation);
        pathTreeWalk$dfsIterator$1.f175883r = obj;
        return pathTreeWalk$dfsIterator$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope sequenceScope, Continuation continuation) {
        return ((PathTreeWalk$dfsIterator$1) create(sequenceScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0153  */
    /* JADX WARN: Code duplicated, block: B:45:0x0178  */
    /* JADX WARN: Code duplicated, block: B:50:0x0199  */
    /* JADX WARN: Code duplicated, block: B:52:0x019f  */
    /* JADX WARN: Code duplicated, block: B:54:0x01b3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:57:0x01cc A[PHI: r2 r6 r9 r10 r11 r12
      0x01cc: PHI (r2v11 kotlin.io.path.DirectoryEntriesReader) = (r2v9 kotlin.io.path.DirectoryEntriesReader), (r2v13 kotlin.io.path.DirectoryEntriesReader) binds: [B:51:0x019d, B:56:0x01c0] A[DONT_GENERATE, DONT_INLINE]
      0x01cc: PHI (r6v18 kotlin.collections.ArrayDeque) = (r6v16 kotlin.collections.ArrayDeque), (r6v20 kotlin.collections.ArrayDeque) binds: [B:51:0x019d, B:56:0x01c0] A[DONT_GENERATE, DONT_INLINE]
      0x01cc: PHI (r9v9 kotlin.sequences.SequenceScope) = (r9v7 kotlin.sequences.SequenceScope), (r9v11 kotlin.sequences.SequenceScope) binds: [B:51:0x019d, B:56:0x01c0] A[DONT_GENERATE, DONT_INLINE]
      0x01cc: PHI (r10v16 kotlin.io.path.PathNode) = (r10v9 kotlin.io.path.PathNode), (r10v18 kotlin.io.path.PathNode) binds: [B:51:0x019d, B:56:0x01c0] A[DONT_GENERATE, DONT_INLINE]
      0x01cc: PHI (r11v15 kotlin.io.path.PathTreeWalk) = (r11v12 kotlin.io.path.PathTreeWalk), (r11v25 kotlin.io.path.PathTreeWalk) binds: [B:51:0x019d, B:56:0x01c0] A[DONT_GENERATE, DONT_INLINE]
      0x01cc: PHI (r12v12 java.nio.file.Path) = (r12v10 java.nio.file.Path), (r12v14 java.nio.file.Path) binds: [B:51:0x019d, B:56:0x01c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:60:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:73:0x0193 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x01e2 -> B:39:0x014d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x01e4 -> B:39:0x014d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 561
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.p400io.path.PathTreeWalk$dfsIterator$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
