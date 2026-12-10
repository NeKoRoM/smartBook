package com.kursx.smartbook.p211db.table;

import androidx.core.app.NotificationCompat;
import com.json.C13474fc;
import com.json.C13832nb;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b3\u0018\u0000 \u001e2\u00020\u0001:\u0001CB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u000e\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u0010\u0010\rR$\u0010\u0017\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\u0006R\"\u0010\"\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010%\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R\"\u0010)\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001d\u001a\u0004\b'\u0010\u001f\"\u0004\b(\u0010!R\"\u0010,\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001d\u001a\u0004\b*\u0010\u001f\"\u0004\b+\u0010!R\"\u0010.\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001d\u001a\u0004\b\u001c\u0010\u001f\"\u0004\b-\u0010!R\"\u00103\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010/\u001a\u0004\b&\u00100\"\u0004\b1\u00102R\"\u00107\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010/\u001a\u0004\b5\u00100\"\u0004\b6\u00102R\"\u0010=\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b8\u0010:\"\u0004\b;\u0010<R\"\u0010@\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010\u001d\u001a\u0004\b>\u0010\u001f\"\u0004\b?\u0010!R\"\u0010B\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b4\u0010\u001f\"\u0004\bA\u0010!¨\u0006D"}, m150671d2 = {"Lcom/kursx/smartbook/db/table/BookStatisticsEntity;", "", "<init>", "()V", "", "filename", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "readingTimeRepository", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "", "o", "", "Ljava/lang/Long;", C13832nb.f102296q, "()Ljava/lang/Long;", "z", "(Ljava/lang/Long;)V", BaseEntity.f107935ID, "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, CampaignEx.JSON_KEY_AD_Q, C13474fc.c.f100190b, "c", "I", "m", "()I", "y", "(I)V", "timeInSeconds", "h", "u", "readWords", "e", "g", "t", NotificationCompat.CATEGORY_PROGRESS, "f", "s", "grade", TtmlNode.TAG_P, "clicks", "Z", "()Z", "r", "(Z)V", "finished", "i", CampaignEx.JSON_KEY_AD_K, "x", "sent", "j", "J", "()J", "w", "(J)V", "remainTimeMilliSeconds", "getAllTimeSeconds", "setAllTimeSeconds", "allTimeSeconds", "v", "readingSpeed", "Companion", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BookStatisticsEntity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Long _id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private String fileName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int timeInSeconds;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int readWords;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int progress;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int grade;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int clicks;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean finished;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean sent;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private long remainTimeMilliSeconds;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int allTimeSeconds;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int readingSpeed;

    public BookStatisticsEntity() {
        this.fileName = "";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BookStatisticsEntity(String filename) {
        this();
        Intrinsics.m151744j(filename, "filename");
        this.fileName = filename;
    }

    /* JADX INFO: renamed from: a */
    public final String m101722a() {
        return CollectionsKt.m151091E0(CollectionsKt.m151134n0(StringsKt.m157995O0(this.fileName, new String[]{"."}, false, 0, 6, null), 1), ".", null, null, 0, null, null, 62, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m101723b(ReadingTimeRepository readingTimeRepository, Continuation continuation) {
        BookStatisticsEntity$getAllTimeInSeconds$1 bookStatisticsEntity$getAllTimeInSeconds$1;
        BookStatisticsEntity bookStatisticsEntity;
        BookStatisticsEntity bookStatisticsEntity2;
        ReadingTimeRepository readingTimeRepository2;
        int i3;
        BookStatisticsEntity bookStatisticsEntity3;
        int iIntValue;
        BookStatisticsEntity bookStatisticsEntity4;
        if (continuation instanceof BookStatisticsEntity$getAllTimeInSeconds$1) {
            bookStatisticsEntity$getAllTimeInSeconds$1 = (BookStatisticsEntity$getAllTimeInSeconds$1) continuation;
            int i4 = bookStatisticsEntity$getAllTimeInSeconds$1.f108213r;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                bookStatisticsEntity$getAllTimeInSeconds$1.f108213r = i4 - Integer.MIN_VALUE;
            } else {
                bookStatisticsEntity$getAllTimeInSeconds$1 = new BookStatisticsEntity$getAllTimeInSeconds$1(this, continuation);
            }
        } else {
            bookStatisticsEntity$getAllTimeInSeconds$1 = new BookStatisticsEntity$getAllTimeInSeconds$1(this, continuation);
        }
        Object objMo101613s = bookStatisticsEntity$getAllTimeInSeconds$1.f108211p;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = bookStatisticsEntity$getAllTimeInSeconds$1.f108213r;
        if (i5 != 0) {
            if (i5 == 1) {
                i3 = bookStatisticsEntity$getAllTimeInSeconds$1.f108210o;
                bookStatisticsEntity3 = (BookStatisticsEntity) bookStatisticsEntity$getAllTimeInSeconds$1.f108209n;
                readingTimeRepository2 = (ReadingTimeRepository) bookStatisticsEntity$getAllTimeInSeconds$1.f108208m;
                bookStatisticsEntity2 = (BookStatisticsEntity) bookStatisticsEntity$getAllTimeInSeconds$1.f108207l;
                ResultKt.m150695b(objMo101613s);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iIntValue = bookStatisticsEntity$getAllTimeInSeconds$1.f108210o;
                bookStatisticsEntity4 = (BookStatisticsEntity) bookStatisticsEntity$getAllTimeInSeconds$1.f108208m;
                bookStatisticsEntity = (BookStatisticsEntity) bookStatisticsEntity$getAllTimeInSeconds$1.f108207l;
                ResultKt.m150695b(objMo101613s);
            }
            bookStatisticsEntity4.allTimeSeconds = iIntValue + ((Number) objMo101613s).intValue();
            return Boxing.m151437e(bookStatisticsEntity.allTimeSeconds);
        }
        ResultKt.m150695b(objMo101613s);
        if (this.allTimeSeconds == 0) {
            int i6 = this.timeInSeconds;
            String str = this.fileName;
            bookStatisticsEntity$getAllTimeInSeconds$1.f108207l = this;
            bookStatisticsEntity$getAllTimeInSeconds$1.f108208m = readingTimeRepository;
            bookStatisticsEntity$getAllTimeInSeconds$1.f108209n = this;
            bookStatisticsEntity$getAllTimeInSeconds$1.f108210o = i6;
            bookStatisticsEntity$getAllTimeInSeconds$1.f108213r = 1;
            Object objMo101607m = readingTimeRepository.mo101607m(str, bookStatisticsEntity$getAllTimeInSeconds$1);
            if (objMo101607m == objF) {
                return objF;
            }
            bookStatisticsEntity2 = this;
            readingTimeRepository2 = readingTimeRepository;
            i3 = i6;
            objMo101613s = objMo101607m;
            bookStatisticsEntity3 = bookStatisticsEntity2;
        } else {
            bookStatisticsEntity = this;
        }
        return Boxing.m151437e(bookStatisticsEntity.allTimeSeconds);
        iIntValue = i3 + ((Number) objMo101613s).intValue();
        String strM101722a = bookStatisticsEntity2.m101722a();
        bookStatisticsEntity$getAllTimeInSeconds$1.f108207l = bookStatisticsEntity2;
        bookStatisticsEntity$getAllTimeInSeconds$1.f108208m = bookStatisticsEntity3;
        bookStatisticsEntity$getAllTimeInSeconds$1.f108209n = null;
        bookStatisticsEntity$getAllTimeInSeconds$1.f108210o = iIntValue;
        bookStatisticsEntity$getAllTimeInSeconds$1.f108213r = 2;
        objMo101613s = readingTimeRepository2.mo101613s(strM101722a, bookStatisticsEntity$getAllTimeInSeconds$1);
        if (objMo101613s == objF) {
            return objF;
        }
        bookStatisticsEntity4 = bookStatisticsEntity3;
        bookStatisticsEntity = bookStatisticsEntity2;
        bookStatisticsEntity4.allTimeSeconds = iIntValue + ((Number) objMo101613s).intValue();
        return Boxing.m151437e(bookStatisticsEntity.allTimeSeconds);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getClicks() {
        return this.clicks;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getFinished() {
        return this.finished;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getGrade() {
        return this.grade;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getReadWords() {
        return this.readWords;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getReadingSpeed() {
        return this.readingSpeed;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final long getRemainTimeMilliSeconds() {
        return this.remainTimeMilliSeconds;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getSent() {
        return this.sent;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: l */
    public final Object m101733l(ReadingTimeRepository readingTimeRepository, Continuation continuation) {
        BookStatisticsEntity$getSpeed$1 bookStatisticsEntity$getSpeed$1;
        BookStatisticsEntity bookStatisticsEntity;
        if (continuation instanceof BookStatisticsEntity$getSpeed$1) {
            bookStatisticsEntity$getSpeed$1 = (BookStatisticsEntity$getSpeed$1) continuation;
            int i3 = bookStatisticsEntity$getSpeed$1.f108217o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bookStatisticsEntity$getSpeed$1.f108217o = i3 - Integer.MIN_VALUE;
            } else {
                bookStatisticsEntity$getSpeed$1 = new BookStatisticsEntity$getSpeed$1(this, continuation);
            }
        } else {
            bookStatisticsEntity$getSpeed$1 = new BookStatisticsEntity$getSpeed$1(this, continuation);
        }
        Object objM101723b = bookStatisticsEntity$getSpeed$1.f108215m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bookStatisticsEntity$getSpeed$1.f108217o;
        if (i4 == 0) {
            ResultKt.m150695b(objM101723b);
            bookStatisticsEntity$getSpeed$1.f108214l = this;
            bookStatisticsEntity$getSpeed$1.f108217o = 1;
            objM101723b = m101723b(readingTimeRepository, bookStatisticsEntity$getSpeed$1);
            if (objM101723b == objF) {
                return objF;
            }
            bookStatisticsEntity = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bookStatisticsEntity = (BookStatisticsEntity) bookStatisticsEntity$getSpeed$1.f108214l;
            ResultKt.m150695b(objM101723b);
        }
        int iIntValue = ((Number) objM101723b).intValue();
        return iIntValue == 0 ? Boxing.m151437e(0) : Boxing.m151437e((bookStatisticsEntity.readWords * 60) / iIntValue);
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getTimeInSeconds() {
        return this.timeInSeconds;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Long get_id() {
        return this._id;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: o */
    public final Object m101736o(ReadingTimeRepository readingTimeRepository, Continuation continuation) {
        BookStatisticsEntity$isSpeedReal$1 bookStatisticsEntity$isSpeedReal$1;
        BookStatisticsEntity bookStatisticsEntity;
        if (continuation instanceof BookStatisticsEntity$isSpeedReal$1) {
            bookStatisticsEntity$isSpeedReal$1 = (BookStatisticsEntity$isSpeedReal$1) continuation;
            int i3 = bookStatisticsEntity$isSpeedReal$1.f108222p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bookStatisticsEntity$isSpeedReal$1.f108222p = i3 - Integer.MIN_VALUE;
            } else {
                bookStatisticsEntity$isSpeedReal$1 = new BookStatisticsEntity$isSpeedReal$1(this, continuation);
            }
        } else {
            bookStatisticsEntity$isSpeedReal$1 = new BookStatisticsEntity$isSpeedReal$1(this, continuation);
        }
        Object objM101723b = bookStatisticsEntity$isSpeedReal$1.f108220n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bookStatisticsEntity$isSpeedReal$1.f108222p;
        if (i4 != 0) {
            if (i4 == 1) {
                readingTimeRepository = (ReadingTimeRepository) bookStatisticsEntity$isSpeedReal$1.f108219m;
                bookStatisticsEntity = (BookStatisticsEntity) bookStatisticsEntity$isSpeedReal$1.f108218l;
                ResultKt.m150695b(objM101723b);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM101723b);
            }
            boolean z2 = ((Number) objM101723b).intValue() < 2000;
            return Boxing.m151433a(z2);
        }
        ResultKt.m150695b(objM101723b);
        bookStatisticsEntity$isSpeedReal$1.f108218l = this;
        bookStatisticsEntity$isSpeedReal$1.f108219m = readingTimeRepository;
        bookStatisticsEntity$isSpeedReal$1.f108222p = 1;
        objM101723b = m101723b(readingTimeRepository, bookStatisticsEntity$isSpeedReal$1);
        if (objM101723b == objF) {
            return objF;
        }
        bookStatisticsEntity = this;
        if (((Number) objM101723b).intValue() != 0) {
            bookStatisticsEntity$isSpeedReal$1.f108218l = null;
            bookStatisticsEntity$isSpeedReal$1.f108219m = null;
            bookStatisticsEntity$isSpeedReal$1.f108222p = 2;
            objM101723b = bookStatisticsEntity.m101733l(readingTimeRepository, bookStatisticsEntity$isSpeedReal$1);
            if (objM101723b == objF) {
                return objF;
            }
            if (((Number) objM101723b).intValue() < 2000) {
            }
        }
        return Boxing.m151433a(z2);
    }

    /* JADX INFO: renamed from: p */
    public final void m101737p(int i3) {
        this.clicks = i3;
    }

    /* JADX INFO: renamed from: q */
    public final void m101738q(String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.fileName = str;
    }

    /* JADX INFO: renamed from: r */
    public final void m101739r(boolean z2) {
        this.finished = z2;
    }

    /* JADX INFO: renamed from: s */
    public final void m101740s(int i3) {
        this.grade = i3;
    }

    /* JADX INFO: renamed from: t */
    public final void m101741t(int i3) {
        this.progress = i3;
    }

    /* JADX INFO: renamed from: u */
    public final void m101742u(int i3) {
        this.readWords = i3;
    }

    /* JADX INFO: renamed from: v */
    public final void m101743v(int i3) {
        this.readingSpeed = i3;
    }

    /* JADX INFO: renamed from: w */
    public final void m101744w(long j3) {
        this.remainTimeMilliSeconds = j3;
    }

    /* JADX INFO: renamed from: x */
    public final void m101745x(boolean z2) {
        this.sent = z2;
    }

    /* JADX INFO: renamed from: y */
    public final void m101746y(int i3) {
        this.timeInSeconds = i3;
    }

    /* JADX INFO: renamed from: z */
    public final void m101747z(Long l2) {
        this._id = l2;
    }
}
