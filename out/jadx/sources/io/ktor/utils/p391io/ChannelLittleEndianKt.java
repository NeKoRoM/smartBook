package io.ktor.utils.p391io;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.core.ByteOrder;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u001f\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086Hø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0005\u001a\u001f\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\u0005\u001a\u001f\u0010\r\u001a\u00020\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086Hø\u0001\u0000¢\u0006\u0004\b\r\u0010\u0005\u001a\u0017\u0010\u000e\u001a\u00020\u0003*\u00020\u0000H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0010\u001a\u00020\u0006*\u00020\u0000H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u0017\u0010\u0011\u001a\u00020\b*\u00020\u0000H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u000f\u001a\u0017\u0010\u0012\u001a\u00020\n*\u00020\u0000H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u000f\u001a\u0017\u0010\u0013\u001a\u00020\f*\u00020\u0000H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, m150671d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "Lio/ktor/utils/io/core/ByteOrder;", "byteOrder", "", "i", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/core/ByteOrder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "e", "", "g", "", "c", "", "a", "j", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "h", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChannelLittleEndianKt {

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 176)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f169985a;

        static {
            int[] iArr = new int[ByteOrder.values().length];
            try {
                iArr[ByteOrder.f170108f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f169985a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m148639a(ByteReadChannel byteReadChannel, ByteOrder byteOrder, Continuation continuation) {
        ChannelLittleEndianKt$readDouble$1 channelLittleEndianKt$readDouble$1;
        if (continuation instanceof ChannelLittleEndianKt$readDouble$1) {
            channelLittleEndianKt$readDouble$1 = (ChannelLittleEndianKt$readDouble$1) continuation;
            int i3 = channelLittleEndianKt$readDouble$1.f169988n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                channelLittleEndianKt$readDouble$1.f169988n = i3 - Integer.MIN_VALUE;
            } else {
                channelLittleEndianKt$readDouble$1 = new ChannelLittleEndianKt$readDouble$1(continuation);
            }
        } else {
            channelLittleEndianKt$readDouble$1 = new ChannelLittleEndianKt$readDouble$1(continuation);
        }
        Object objMo148414C = channelLittleEndianKt$readDouble$1.f169987m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = channelLittleEndianKt$readDouble$1.f169988n;
        if (i4 == 0) {
            ResultKt.m150695b(objMo148414C);
            channelLittleEndianKt$readDouble$1.f169986l = byteOrder;
            channelLittleEndianKt$readDouble$1.f169988n = 1;
            objMo148414C = byteReadChannel.mo148414C(channelLittleEndianKt$readDouble$1);
            if (objMo148414C == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteOrder = (ByteOrder) channelLittleEndianKt$readDouble$1.f169986l;
            ResultKt.m150695b(objMo148414C);
        }
        return WhenMappings.f169985a[byteOrder.ordinal()] == 1 ? objMo148414C : Boxing.m151435c(Double.longBitsToDouble(Long.reverseBytes(Double.doubleToRawLongBits(((Number) objMo148414C).doubleValue()))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m148640b(ByteReadChannel byteReadChannel, Continuation continuation) {
        ChannelLittleEndianKt$readDoubleLittleEndian$1 channelLittleEndianKt$readDoubleLittleEndian$1;
        if (continuation instanceof ChannelLittleEndianKt$readDoubleLittleEndian$1) {
            channelLittleEndianKt$readDoubleLittleEndian$1 = (ChannelLittleEndianKt$readDoubleLittleEndian$1) continuation;
            int i3 = channelLittleEndianKt$readDoubleLittleEndian$1.f169990m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                channelLittleEndianKt$readDoubleLittleEndian$1.f169990m = i3 - Integer.MIN_VALUE;
            } else {
                channelLittleEndianKt$readDoubleLittleEndian$1 = new ChannelLittleEndianKt$readDoubleLittleEndian$1(continuation);
            }
        } else {
            channelLittleEndianKt$readDoubleLittleEndian$1 = new ChannelLittleEndianKt$readDoubleLittleEndian$1(continuation);
        }
        Object objMo148414C = channelLittleEndianKt$readDoubleLittleEndian$1.f169989l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = channelLittleEndianKt$readDoubleLittleEndian$1.f169990m;
        if (i4 == 0) {
            ResultKt.m150695b(objMo148414C);
            channelLittleEndianKt$readDoubleLittleEndian$1.f169990m = 1;
            objMo148414C = byteReadChannel.mo148414C(channelLittleEndianKt$readDoubleLittleEndian$1);
            if (objMo148414C == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objMo148414C);
        }
        return Boxing.m151435c(Double.longBitsToDouble(Long.reverseBytes(Double.doubleToRawLongBits(((Number) objMo148414C).doubleValue()))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m148641c(ByteReadChannel byteReadChannel, ByteOrder byteOrder, Continuation continuation) {
        ChannelLittleEndianKt$readFloat$1 channelLittleEndianKt$readFloat$1;
        if (continuation instanceof ChannelLittleEndianKt$readFloat$1) {
            channelLittleEndianKt$readFloat$1 = (ChannelLittleEndianKt$readFloat$1) continuation;
            int i3 = channelLittleEndianKt$readFloat$1.f169993n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                channelLittleEndianKt$readFloat$1.f169993n = i3 - Integer.MIN_VALUE;
            } else {
                channelLittleEndianKt$readFloat$1 = new ChannelLittleEndianKt$readFloat$1(continuation);
            }
        } else {
            channelLittleEndianKt$readFloat$1 = new ChannelLittleEndianKt$readFloat$1(continuation);
        }
        Object objMo148472u = channelLittleEndianKt$readFloat$1.f169992m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = channelLittleEndianKt$readFloat$1.f169993n;
        if (i4 == 0) {
            ResultKt.m150695b(objMo148472u);
            channelLittleEndianKt$readFloat$1.f169991l = byteOrder;
            channelLittleEndianKt$readFloat$1.f169993n = 1;
            objMo148472u = byteReadChannel.mo148472u(channelLittleEndianKt$readFloat$1);
            if (objMo148472u == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteOrder = (ByteOrder) channelLittleEndianKt$readFloat$1.f169991l;
            ResultKt.m150695b(objMo148472u);
        }
        return WhenMappings.f169985a[byteOrder.ordinal()] == 1 ? objMo148472u : Boxing.m151436d(Float.intBitsToFloat(Integer.reverseBytes(Float.floatToRawIntBits(((Number) objMo148472u).floatValue()))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m148642d(ByteReadChannel byteReadChannel, Continuation continuation) {
        ChannelLittleEndianKt$readFloatLittleEndian$1 channelLittleEndianKt$readFloatLittleEndian$1;
        if (continuation instanceof ChannelLittleEndianKt$readFloatLittleEndian$1) {
            channelLittleEndianKt$readFloatLittleEndian$1 = (ChannelLittleEndianKt$readFloatLittleEndian$1) continuation;
            int i3 = channelLittleEndianKt$readFloatLittleEndian$1.f169995m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                channelLittleEndianKt$readFloatLittleEndian$1.f169995m = i3 - Integer.MIN_VALUE;
            } else {
                channelLittleEndianKt$readFloatLittleEndian$1 = new ChannelLittleEndianKt$readFloatLittleEndian$1(continuation);
            }
        } else {
            channelLittleEndianKt$readFloatLittleEndian$1 = new ChannelLittleEndianKt$readFloatLittleEndian$1(continuation);
        }
        Object objMo148472u = channelLittleEndianKt$readFloatLittleEndian$1.f169994l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = channelLittleEndianKt$readFloatLittleEndian$1.f169995m;
        if (i4 == 0) {
            ResultKt.m150695b(objMo148472u);
            channelLittleEndianKt$readFloatLittleEndian$1.f169995m = 1;
            objMo148472u = byteReadChannel.mo148472u(channelLittleEndianKt$readFloatLittleEndian$1);
            if (objMo148472u == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objMo148472u);
        }
        return Boxing.m151436d(Float.intBitsToFloat(Integer.reverseBytes(Float.floatToRawIntBits(((Number) objMo148472u).floatValue()))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public static final Object m148643e(ByteReadChannel byteReadChannel, ByteOrder byteOrder, Continuation continuation) {
        ChannelLittleEndianKt$readInt$1 channelLittleEndianKt$readInt$1;
        if (continuation instanceof ChannelLittleEndianKt$readInt$1) {
            channelLittleEndianKt$readInt$1 = (ChannelLittleEndianKt$readInt$1) continuation;
            int i3 = channelLittleEndianKt$readInt$1.f169998n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                channelLittleEndianKt$readInt$1.f169998n = i3 - Integer.MIN_VALUE;
            } else {
                channelLittleEndianKt$readInt$1 = new ChannelLittleEndianKt$readInt$1(continuation);
            }
        } else {
            channelLittleEndianKt$readInt$1 = new ChannelLittleEndianKt$readInt$1(continuation);
        }
        Object objMo148471t = channelLittleEndianKt$readInt$1.f169997m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = channelLittleEndianKt$readInt$1.f169998n;
        if (i4 == 0) {
            ResultKt.m150695b(objMo148471t);
            channelLittleEndianKt$readInt$1.f169996l = byteOrder;
            channelLittleEndianKt$readInt$1.f169998n = 1;
            objMo148471t = byteReadChannel.mo148471t(channelLittleEndianKt$readInt$1);
            if (objMo148471t == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteOrder = (ByteOrder) channelLittleEndianKt$readInt$1.f169996l;
            ResultKt.m150695b(objMo148471t);
        }
        return WhenMappings.f169985a[byteOrder.ordinal()] == 1 ? objMo148471t : Boxing.m151437e(Integer.reverseBytes(((Number) objMo148471t).intValue()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public static final Object m148644f(ByteReadChannel byteReadChannel, Continuation continuation) {
        ChannelLittleEndianKt$readIntLittleEndian$1 channelLittleEndianKt$readIntLittleEndian$1;
        if (continuation instanceof ChannelLittleEndianKt$readIntLittleEndian$1) {
            channelLittleEndianKt$readIntLittleEndian$1 = (ChannelLittleEndianKt$readIntLittleEndian$1) continuation;
            int i3 = channelLittleEndianKt$readIntLittleEndian$1.f170000m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                channelLittleEndianKt$readIntLittleEndian$1.f170000m = i3 - Integer.MIN_VALUE;
            } else {
                channelLittleEndianKt$readIntLittleEndian$1 = new ChannelLittleEndianKt$readIntLittleEndian$1(continuation);
            }
        } else {
            channelLittleEndianKt$readIntLittleEndian$1 = new ChannelLittleEndianKt$readIntLittleEndian$1(continuation);
        }
        Object objMo148471t = channelLittleEndianKt$readIntLittleEndian$1.f169999l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = channelLittleEndianKt$readIntLittleEndian$1.f170000m;
        if (i4 == 0) {
            ResultKt.m150695b(objMo148471t);
            channelLittleEndianKt$readIntLittleEndian$1.f170000m = 1;
            objMo148471t = byteReadChannel.mo148471t(channelLittleEndianKt$readIntLittleEndian$1);
            if (objMo148471t == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objMo148471t);
        }
        return Boxing.m151437e(Integer.reverseBytes(((Number) objMo148471t).intValue()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public static final Object m148645g(ByteReadChannel byteReadChannel, ByteOrder byteOrder, Continuation continuation) {
        ChannelLittleEndianKt$readLong$1 channelLittleEndianKt$readLong$1;
        if (continuation instanceof ChannelLittleEndianKt$readLong$1) {
            channelLittleEndianKt$readLong$1 = (ChannelLittleEndianKt$readLong$1) continuation;
            int i3 = channelLittleEndianKt$readLong$1.f170003n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                channelLittleEndianKt$readLong$1.f170003n = i3 - Integer.MIN_VALUE;
            } else {
                channelLittleEndianKt$readLong$1 = new ChannelLittleEndianKt$readLong$1(continuation);
            }
        } else {
            channelLittleEndianKt$readLong$1 = new ChannelLittleEndianKt$readLong$1(continuation);
        }
        Object objMo148418G = channelLittleEndianKt$readLong$1.f170002m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = channelLittleEndianKt$readLong$1.f170003n;
        if (i4 == 0) {
            ResultKt.m150695b(objMo148418G);
            channelLittleEndianKt$readLong$1.f170001l = byteOrder;
            channelLittleEndianKt$readLong$1.f170003n = 1;
            objMo148418G = byteReadChannel.mo148418G(channelLittleEndianKt$readLong$1);
            if (objMo148418G == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteOrder = (ByteOrder) channelLittleEndianKt$readLong$1.f170001l;
            ResultKt.m150695b(objMo148418G);
        }
        return WhenMappings.f169985a[byteOrder.ordinal()] == 1 ? objMo148418G : Boxing.m151438f(Long.reverseBytes(((Number) objMo148418G).longValue()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public static final Object m148646h(ByteReadChannel byteReadChannel, Continuation continuation) {
        ChannelLittleEndianKt$readLongLittleEndian$1 channelLittleEndianKt$readLongLittleEndian$1;
        if (continuation instanceof ChannelLittleEndianKt$readLongLittleEndian$1) {
            channelLittleEndianKt$readLongLittleEndian$1 = (ChannelLittleEndianKt$readLongLittleEndian$1) continuation;
            int i3 = channelLittleEndianKt$readLongLittleEndian$1.f170005m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                channelLittleEndianKt$readLongLittleEndian$1.f170005m = i3 - Integer.MIN_VALUE;
            } else {
                channelLittleEndianKt$readLongLittleEndian$1 = new ChannelLittleEndianKt$readLongLittleEndian$1(continuation);
            }
        } else {
            channelLittleEndianKt$readLongLittleEndian$1 = new ChannelLittleEndianKt$readLongLittleEndian$1(continuation);
        }
        Object objMo148418G = channelLittleEndianKt$readLongLittleEndian$1.f170004l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = channelLittleEndianKt$readLongLittleEndian$1.f170005m;
        if (i4 == 0) {
            ResultKt.m150695b(objMo148418G);
            channelLittleEndianKt$readLongLittleEndian$1.f170005m = 1;
            objMo148418G = byteReadChannel.mo148418G(channelLittleEndianKt$readLongLittleEndian$1);
            if (objMo148418G == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objMo148418G);
        }
        return Boxing.m151438f(Long.reverseBytes(((Number) objMo148418G).longValue()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public static final Object m148647i(ByteReadChannel byteReadChannel, ByteOrder byteOrder, Continuation continuation) {
        ChannelLittleEndianKt$readShort$1 channelLittleEndianKt$readShort$1;
        if (continuation instanceof ChannelLittleEndianKt$readShort$1) {
            channelLittleEndianKt$readShort$1 = (ChannelLittleEndianKt$readShort$1) continuation;
            int i3 = channelLittleEndianKt$readShort$1.f170008n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                channelLittleEndianKt$readShort$1.f170008n = i3 - Integer.MIN_VALUE;
            } else {
                channelLittleEndianKt$readShort$1 = new ChannelLittleEndianKt$readShort$1(continuation);
            }
        } else {
            channelLittleEndianKt$readShort$1 = new ChannelLittleEndianKt$readShort$1(continuation);
        }
        Object objMo148420I = channelLittleEndianKt$readShort$1.f170007m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = channelLittleEndianKt$readShort$1.f170008n;
        if (i4 == 0) {
            ResultKt.m150695b(objMo148420I);
            channelLittleEndianKt$readShort$1.f170006l = byteOrder;
            channelLittleEndianKt$readShort$1.f170008n = 1;
            objMo148420I = byteReadChannel.mo148420I(channelLittleEndianKt$readShort$1);
            if (objMo148420I == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteOrder = (ByteOrder) channelLittleEndianKt$readShort$1.f170006l;
            ResultKt.m150695b(objMo148420I);
        }
        return WhenMappings.f169985a[byteOrder.ordinal()] == 1 ? objMo148420I : Boxing.m151439g(Short.reverseBytes(((Number) objMo148420I).shortValue()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public static final Object m148648j(ByteReadChannel byteReadChannel, Continuation continuation) {
        ChannelLittleEndianKt$readShortLittleEndian$1 channelLittleEndianKt$readShortLittleEndian$1;
        if (continuation instanceof ChannelLittleEndianKt$readShortLittleEndian$1) {
            channelLittleEndianKt$readShortLittleEndian$1 = (ChannelLittleEndianKt$readShortLittleEndian$1) continuation;
            int i3 = channelLittleEndianKt$readShortLittleEndian$1.f170010m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                channelLittleEndianKt$readShortLittleEndian$1.f170010m = i3 - Integer.MIN_VALUE;
            } else {
                channelLittleEndianKt$readShortLittleEndian$1 = new ChannelLittleEndianKt$readShortLittleEndian$1(continuation);
            }
        } else {
            channelLittleEndianKt$readShortLittleEndian$1 = new ChannelLittleEndianKt$readShortLittleEndian$1(continuation);
        }
        Object objMo148420I = channelLittleEndianKt$readShortLittleEndian$1.f170009l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = channelLittleEndianKt$readShortLittleEndian$1.f170010m;
        if (i4 == 0) {
            ResultKt.m150695b(objMo148420I);
            channelLittleEndianKt$readShortLittleEndian$1.f170010m = 1;
            objMo148420I = byteReadChannel.mo148420I(channelLittleEndianKt$readShortLittleEndian$1);
            if (objMo148420I == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objMo148420I);
        }
        return Boxing.m151439g(Short.reverseBytes(((Number) objMo148420I).shortValue()));
    }
}
