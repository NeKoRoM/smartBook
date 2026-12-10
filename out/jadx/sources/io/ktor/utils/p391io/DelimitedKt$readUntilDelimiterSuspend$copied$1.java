package io.ktor.utils.p391io;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/LookAheadSuspendSession;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.DelimitedKt$readUntilDelimiterSuspend$copied$1", m151441f = "Delimited.kt", m151442l = {79, TsExtractor.TS_STREAM_TYPE_DVBSUBS}, m151443m = "invokeSuspend")
final class DelimitedKt$readUntilDelimiterSuspend$copied$1 extends SuspendLambda implements Function2<LookAheadSuspendSession, Continuation<? super Integer>, Object> {

    /* JADX INFO: renamed from: l */
    int f170041l;

    /* JADX INFO: renamed from: m */
    int f170042m;

    /* JADX INFO: renamed from: n */
    private /* synthetic */ Object f170043n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ int f170044o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ByteBuffer f170045p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ ByteBuffer f170046q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Ref.BooleanRef f170047r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ ByteReadChannel f170048s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelimitedKt$readUntilDelimiterSuspend$copied$1(int i3, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, Ref.BooleanRef booleanRef, ByteReadChannel byteReadChannel, Continuation continuation) {
        super(2, continuation);
        this.f170044o = i3;
        this.f170045p = byteBuffer;
        this.f170046q = byteBuffer2;
        this.f170047r = booleanRef;
        this.f170048s = byteReadChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DelimitedKt$readUntilDelimiterSuspend$copied$1 delimitedKt$readUntilDelimiterSuspend$copied$1 = new DelimitedKt$readUntilDelimiterSuspend$copied$1(this.f170044o, this.f170045p, this.f170046q, this.f170047r, this.f170048s, continuation);
        delimitedKt$readUntilDelimiterSuspend$copied$1.f170043n = obj;
        return delimitedKt$readUntilDelimiterSuspend$copied$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(LookAheadSuspendSession lookAheadSuspendSession, Continuation continuation) {
        return ((DelimitedKt$readUntilDelimiterSuspend$copied$1) create(lookAheadSuspendSession, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0059  */
    /* JADX WARN: Code duplicated, block: B:20:0x005e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    /* JADX WARN: Code duplicated, block: B:25:0x0079 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x007e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0083  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0091, code lost:
    
        if (r6.f170047r.f175962b == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007a, code lost:
    
        r1 = r1 + r7;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0077 -> B:26:0x007a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        LookAheadSuspendSession lookAheadSuspendSession;
        int i3;
        LookAheadSuspendSession lookAheadSuspendSession2;
        int iM148671j;
        int iRemaining;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = this.f170042m;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            lookAheadSuspendSession = (LookAheadSuspendSession) this.f170043n;
            i3 = this.f170044o;
            this.f170043n = lookAheadSuspendSession;
            this.f170041l = i3;
            this.f170042m = 1;
            if (lookAheadSuspendSession.mo148445b(1, this) == objF) {
                return objF;
            }
            lookAheadSuspendSession2 = lookAheadSuspendSession;
            iM148671j = DelimitedKt.m148671j(lookAheadSuspendSession2, this.f170045p, this.f170046q);
            if (iM148671j != 0) {
                if (DelimitedKt.m148670i(lookAheadSuspendSession2, this.f170045p) != this.f170045p.remaining()) {
                    this.f170047r.f175962b = true;
                } else if (!this.f170048s.mo148464o()) {
                    iRemaining = this.f170045p.remaining();
                    this.f170043n = lookAheadSuspendSession2;
                    this.f170041l = i3;
                    this.f170042m = 2;
                    if (lookAheadSuspendSession2.mo148445b(iRemaining, this) == objF) {
                        return objF;
                    }
                }
                return Boxing.m151437e(i3);
            }
            if (iM148671j <= 0) {
                this.f170047r.f175962b = true;
                i3 += -iM148671j;
            } else {
                i3 += -iM148671j;
            }
        } else if (i4 == 1) {
            i3 = this.f170041l;
            lookAheadSuspendSession2 = (LookAheadSuspendSession) this.f170043n;
            ResultKt.m150695b(obj);
            iM148671j = DelimitedKt.m148671j(lookAheadSuspendSession2, this.f170045p, this.f170046q);
            if (iM148671j != 0) {
                if (DelimitedKt.m148670i(lookAheadSuspendSession2, this.f170045p) != this.f170045p.remaining()) {
                    this.f170047r.f175962b = true;
                } else if (!this.f170048s.mo148464o()) {
                    iRemaining = this.f170045p.remaining();
                    this.f170043n = lookAheadSuspendSession2;
                    this.f170041l = i3;
                    this.f170042m = 2;
                    if (lookAheadSuspendSession2.mo148445b(iRemaining, this) == objF) {
                        return objF;
                    }
                }
                return Boxing.m151437e(i3);
            }
            if (iM148671j <= 0) {
                this.f170047r.f175962b = true;
                i3 += -iM148671j;
            } else {
                i3 += -iM148671j;
            }
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = this.f170041l;
            lookAheadSuspendSession2 = (LookAheadSuspendSession) this.f170043n;
            ResultKt.m150695b(obj);
        }
        lookAheadSuspendSession = lookAheadSuspendSession2;
        if (this.f170046q.hasRemaining()) {
        }
        return Boxing.m151437e(i3);
    }
}
