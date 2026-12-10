package io.ktor.utils.p391io.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0007\u0018\u0019\u001a\u001b\u001c\u001d\u001eB\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\f\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014\u0082\u0001\u0007\u001f !\"#$%¨\u0006&"}, m150671d2 = {"Lio/ktor/utils/io/internal/ReadWriteBufferState;", "", "Ljava/nio/ByteBuffer;", "backingBuffer", "Lio/ktor/utils/io/internal/RingBufferCapacity;", "capacity", "<init>", "(Ljava/nio/ByteBuffer;Lio/ktor/utils/io/internal/RingBufferCapacity;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lio/ktor/utils/io/internal/ReadWriteBufferState;", "e", "f", "g", "a", "Ljava/nio/ByteBuffer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/utils/io/internal/RingBufferCapacity;", "", "()Z", "idle", "()Ljava/nio/ByteBuffer;", "readBuffer", "c", "writeBuffer", "IdleEmpty", "IdleNonEmpty", "Initial", "Reading", "ReadingWriting", "Terminated", "Writing", "Lio/ktor/utils/io/internal/ReadWriteBufferState$IdleEmpty;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$IdleNonEmpty;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Reading;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$ReadingWriting;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Terminated;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Writing;", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class ReadWriteBufferState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ByteBuffer backingBuffer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final RingBufferCapacity capacity;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lio/ktor/utils/io/internal/ReadWriteBufferState$IdleEmpty;", "Lio/ktor/utils/io/internal/ReadWriteBufferState;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "a", "()Z", "idle", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class IdleEmpty extends ReadWriteBufferState {

        /* JADX INFO: renamed from: c */
        public static final IdleEmpty f170202c = new IdleEmpty();

        private IdleEmpty() {
            super(ReadWriteBufferStateKt.m149092a(), ReadWriteBufferStateKt.m149093b(), null);
        }

        @Override // io.ktor.utils.p391io.internal.ReadWriteBufferState
        /* JADX INFO: renamed from: a */
        public boolean mo149070a() {
            return true;
        }

        public String toString() {
            return "IDLE(empty)";
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0010¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Lio/ktor/utils/io/internal/ReadWriteBufferState$IdleNonEmpty;", "Lio/ktor/utils/io/internal/ReadWriteBufferState;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "initial", "<init>", "(Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;)V", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Reading;", "i", "()Lio/ktor/utils/io/internal/ReadWriteBufferState$Reading;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Writing;", "j", "()Lio/ktor/utils/io/internal/ReadWriteBufferState$Writing;", "", "toString", "()Ljava/lang/String;", "c", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "h", "()Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "", "a", "()Z", "idle", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class IdleNonEmpty extends ReadWriteBufferState {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Initial initial;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IdleNonEmpty(Initial initial) {
            super(initial.backingBuffer, initial.capacity, null);
            Intrinsics.m151744j(initial, "initial");
            this.initial = initial;
        }

        @Override // io.ktor.utils.p391io.internal.ReadWriteBufferState
        /* JADX INFO: renamed from: a */
        public boolean mo149070a() {
            return true;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final Initial getInitial() {
            return this.initial;
        }

        @Override // io.ktor.utils.p391io.internal.ReadWriteBufferState
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Reading mo149073d() {
            return this.initial.getReadingState();
        }

        @Override // io.ktor.utils.p391io.internal.ReadWriteBufferState
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Writing mo149074e() {
            return this.initial.getWritingState();
        }

        public String toString() {
            return "IDLE(with buffer)";
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0010¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0013R\u001a\u0010\u001d\u001a\u00020\u00188\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010!\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\nR\u001a\u0010%\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\rR\u001a\u0010*\u001a\u00020&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, m150671d2 = {"Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "Lio/ktor/utils/io/internal/ReadWriteBufferState;", "Ljava/nio/ByteBuffer;", "backingBuffer", "", "reservedSize", "<init>", "(Ljava/nio/ByteBuffer;I)V", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Reading;", "l", "()Lio/ktor/utils/io/internal/ReadWriteBufferState$Reading;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Writing;", "m", "()Lio/ktor/utils/io/internal/ReadWriteBufferState$Writing;", "", "toString", "()Ljava/lang/String;", "c", "Ljava/nio/ByteBuffer;", "()Ljava/nio/ByteBuffer;", "writeBuffer", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "readBuffer", "Lio/ktor/utils/io/internal/ReadWriteBufferState$IdleNonEmpty;", "e", "Lio/ktor/utils/io/internal/ReadWriteBufferState$IdleNonEmpty;", "h", "()Lio/ktor/utils/io/internal/ReadWriteBufferState$IdleNonEmpty;", "idleState", "f", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Reading;", "i", "readingState", "g", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Writing;", CampaignEx.JSON_KEY_AD_K, "writingState", "Lio/ktor/utils/io/internal/ReadWriteBufferState$ReadingWriting;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$ReadingWriting;", "j", "()Lio/ktor/utils/io/internal/ReadWriteBufferState$ReadingWriting;", "readingWritingState", "", "a", "()Z", "idle", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Initial extends ReadWriteBufferState {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final ByteBuffer writeBuffer;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final ByteBuffer readBuffer;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final IdleNonEmpty idleState;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final Reading readingState;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final Writing writingState;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final ReadingWriting readingWritingState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initial(ByteBuffer backingBuffer, int i3) {
            super(backingBuffer, new RingBufferCapacity(backingBuffer.capacity() - i3), null);
            Intrinsics.m151744j(backingBuffer, "backingBuffer");
            if (backingBuffer.position() != 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (backingBuffer.limit() != backingBuffer.capacity()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            ByteBuffer byteBufferDuplicate = backingBuffer.duplicate();
            Intrinsics.m151743i(byteBufferDuplicate, "backingBuffer.duplicate()");
            this.writeBuffer = byteBufferDuplicate;
            ByteBuffer byteBufferDuplicate2 = backingBuffer.duplicate();
            Intrinsics.m151743i(byteBufferDuplicate2, "backingBuffer.duplicate()");
            this.readBuffer = byteBufferDuplicate2;
            this.idleState = new IdleNonEmpty(this);
            this.readingState = new Reading(this);
            this.writingState = new Writing(this);
            this.readingWritingState = new ReadingWriting(this);
        }

        public /* synthetic */ Initial(ByteBuffer byteBuffer, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(byteBuffer, (i4 & 2) != 0 ? 8 : i3);
        }

        @Override // io.ktor.utils.p391io.internal.ReadWriteBufferState
        /* JADX INFO: renamed from: a */
        public boolean mo149070a() {
            throw new IllegalStateException("Not available for initial state");
        }

        @Override // io.ktor.utils.p391io.internal.ReadWriteBufferState
        /* JADX INFO: renamed from: b, reason: from getter */
        public ByteBuffer getReadBuffer() {
            return this.readBuffer;
        }

        @Override // io.ktor.utils.p391io.internal.ReadWriteBufferState
        /* JADX INFO: renamed from: c, reason: from getter */
        public ByteBuffer getWriteBuffer() {
            return this.writeBuffer;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final IdleNonEmpty getIdleState() {
            return this.idleState;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final Reading getReadingState() {
            return this.readingState;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final ReadingWriting getReadingWritingState() {
            return this.readingWritingState;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final Writing getWritingState() {
            return this.writingState;
        }

        @Override // io.ktor.utils.p391io.internal.ReadWriteBufferState
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Reading mo149073d() {
            return this.readingState;
        }

        @Override // io.ktor.utils.p391io.internal.ReadWriteBufferState
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public Writing mo149074e() {
            return this.writingState;
        }

        public String toString() {
            return "Initial";
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0010¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Lio/ktor/utils/io/internal/ReadWriteBufferState$Reading;", "Lio/ktor/utils/io/internal/ReadWriteBufferState;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "initial", "<init>", "(Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;)V", "Lio/ktor/utils/io/internal/ReadWriteBufferState$ReadingWriting;", "h", "()Lio/ktor/utils/io/internal/ReadWriteBufferState$ReadingWriting;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$IdleNonEmpty;", "i", "()Lio/ktor/utils/io/internal/ReadWriteBufferState$IdleNonEmpty;", "", "toString", "()Ljava/lang/String;", "c", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "Ljava/nio/ByteBuffer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/nio/ByteBuffer;", "readBuffer", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Reading extends ReadWriteBufferState {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Initial initial;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Reading(Initial initial) {
            super(initial.backingBuffer, initial.capacity, null);
            Intrinsics.m151744j(initial, "initial");
            this.initial = initial;
        }

        @Override // io.ktor.utils.p391io.internal.ReadWriteBufferState
        /* JADX INFO: renamed from: b */
        public ByteBuffer getReadBuffer() {
            return this.initial.getReadBuffer();
        }

        @Override // io.ktor.utils.p391io.internal.ReadWriteBufferState
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public ReadingWriting mo149074e() {
            return this.initial.getReadingWritingState();
        }

        @Override // io.ktor.utils.p391io.internal.ReadWriteBufferState
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public IdleNonEmpty mo149075f() {
            return this.initial.getIdleState();
        }

        public String toString() {
            return "Reading";
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0010¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0013¨\u0006\u0016"}, m150671d2 = {"Lio/ktor/utils/io/internal/ReadWriteBufferState$ReadingWriting;", "Lio/ktor/utils/io/internal/ReadWriteBufferState;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "initial", "<init>", "(Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;)V", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Writing;", "h", "()Lio/ktor/utils/io/internal/ReadWriteBufferState$Writing;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Reading;", "i", "()Lio/ktor/utils/io/internal/ReadWriteBufferState$Reading;", "", "toString", "()Ljava/lang/String;", "c", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "Ljava/nio/ByteBuffer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/nio/ByteBuffer;", "readBuffer", "writeBuffer", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class ReadingWriting extends ReadWriteBufferState {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Initial initial;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReadingWriting(Initial initial) {
            super(initial.backingBuffer, initial.capacity, null);
            Intrinsics.m151744j(initial, "initial");
            this.initial = initial;
        }

        @Override // io.ktor.utils.p391io.internal.ReadWriteBufferState
        /* JADX INFO: renamed from: b */
        public ByteBuffer getReadBuffer() {
            return this.initial.getReadBuffer();
        }

        @Override // io.ktor.utils.p391io.internal.ReadWriteBufferState
        /* JADX INFO: renamed from: c */
        public ByteBuffer getWriteBuffer() {
            return this.initial.getWriteBuffer();
        }

        @Override // io.ktor.utils.p391io.internal.ReadWriteBufferState
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Writing mo149075f() {
            return this.initial.getWritingState();
        }

        @Override // io.ktor.utils.p391io.internal.ReadWriteBufferState
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Reading mo149076g() {
            return this.initial.getReadingState();
        }

        public String toString() {
            return "Reading+Writing";
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lio/ktor/utils/io/internal/ReadWriteBufferState$Terminated;", "Lio/ktor/utils/io/internal/ReadWriteBufferState;", "()V", "toString", "", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Terminated extends ReadWriteBufferState {

        /* JADX INFO: renamed from: c */
        public static final Terminated f170212c = new Terminated();

        private Terminated() {
            super(ReadWriteBufferStateKt.m149092a(), ReadWriteBufferStateKt.m149093b(), null);
        }

        public String toString() {
            return "Terminated";
        }
    }

    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0010¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Lio/ktor/utils/io/internal/ReadWriteBufferState$Writing;", "Lio/ktor/utils/io/internal/ReadWriteBufferState;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "initial", "<init>", "(Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;)V", "Lio/ktor/utils/io/internal/ReadWriteBufferState$ReadingWriting;", "h", "()Lio/ktor/utils/io/internal/ReadWriteBufferState$ReadingWriting;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$IdleNonEmpty;", "i", "()Lio/ktor/utils/io/internal/ReadWriteBufferState$IdleNonEmpty;", "", "toString", "()Ljava/lang/String;", "c", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "Ljava/nio/ByteBuffer;", "()Ljava/nio/ByteBuffer;", "writeBuffer", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Writing extends ReadWriteBufferState {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Initial initial;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Writing(Initial initial) {
            super(initial.backingBuffer, initial.capacity, null);
            Intrinsics.m151744j(initial, "initial");
            this.initial = initial;
        }

        @Override // io.ktor.utils.p391io.internal.ReadWriteBufferState
        /* JADX INFO: renamed from: c */
        public ByteBuffer getWriteBuffer() {
            return this.initial.getWriteBuffer();
        }

        @Override // io.ktor.utils.p391io.internal.ReadWriteBufferState
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public ReadingWriting mo149073d() {
            return this.initial.getReadingWritingState();
        }

        @Override // io.ktor.utils.p391io.internal.ReadWriteBufferState
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public IdleNonEmpty mo149076g() {
            return this.initial.getIdleState();
        }

        public String toString() {
            return "Writing";
        }
    }

    private ReadWriteBufferState(ByteBuffer byteBuffer, RingBufferCapacity ringBufferCapacity) {
        this.backingBuffer = byteBuffer;
        this.capacity = ringBufferCapacity;
    }

    public /* synthetic */ ReadWriteBufferState(ByteBuffer byteBuffer, RingBufferCapacity ringBufferCapacity, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteBuffer, ringBufferCapacity);
    }

    /* JADX INFO: renamed from: a */
    public boolean mo149070a() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public ByteBuffer getReadBuffer() {
        throw new IllegalStateException(("read buffer is not available in state " + this).toString());
    }

    /* JADX INFO: renamed from: c */
    public ByteBuffer getWriteBuffer() {
        throw new IllegalStateException(("write buffer is not available in state " + this).toString());
    }

    /* JADX INFO: renamed from: d */
    public ReadWriteBufferState mo149073d() {
        throw new IllegalStateException(("ByteChannel[state: " + this + "] Concurrent reading is not supported").toString());
    }

    /* JADX INFO: renamed from: e */
    public ReadWriteBufferState mo149074e() {
        throw new IllegalStateException(("ByteChannel[state: " + this + "] Concurrent writing is not supported").toString());
    }

    /* JADX INFO: renamed from: f */
    public ReadWriteBufferState mo149075f() {
        throw new IllegalStateException(("Unable to stop reading in state " + this).toString());
    }

    /* JADX INFO: renamed from: g */
    public ReadWriteBufferState mo149076g() {
        throw new IllegalStateException(("Unable to stop writing in state " + this).toString());
    }
}
