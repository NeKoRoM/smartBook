package io.ktor.utils.p391io;

import com.google.android.gms.drive.DriveStatusCodes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {1507, DriveStatusCodes.DRIVE_CONTENTS_TOO_LARGE}, m151443m = "awaitFreeSpaceOrDelegate")
final class ByteBufferChannel$awaitFreeSpaceOrDelegate$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169427l;

    /* JADX INFO: renamed from: m */
    Object f169428m;

    /* JADX INFO: renamed from: n */
    int f169429n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f169430o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ByteBufferChannel f169431p;

    /* JADX INFO: renamed from: q */
    int f169432q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$awaitFreeSpaceOrDelegate$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169431p = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169430o = obj;
        this.f169432q |= Integer.MIN_VALUE;
        return this.f169431p.m148305H0(0, null, this);
    }
}
