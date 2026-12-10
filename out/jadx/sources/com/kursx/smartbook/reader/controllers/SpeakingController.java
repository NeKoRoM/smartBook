package com.kursx.smartbook.reader.controllers;

import android.speech.tts.Voice;
import com.kursx.smartbook.shared.TTS;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001\u001aJ?\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m150671d2 = {"Lcom/kursx/smartbook/reader/controllers/SpeakingController;", "", "", "absolutePosition", "Lcom/kursx/smartbook/reader/controllers/SpeakingController$Type;", "type", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "", "text", "Landroid/speech/tts/Voice;", "voice", "", "c", "(ILcom/kursx/smartbook/reader/controllers/SpeakingController$Type;Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;Landroid/speech/tts/Voice;)V", CampaignEx.JSON_NATIVE_VIDEO_PAUSE, "()V", "Lcom/kursx/smartbook/shared/TTS;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/kursx/smartbook/shared/TTS;", "tts", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/kursx/smartbook/reader/controllers/SpeakingPosition;", "a", "()Lkotlinx/coroutines/flow/StateFlow;", "speakingPosition", "Type", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface SpeakingController {

    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m105365a(SpeakingController speakingController, int i3, Type type, CoroutineScope coroutineScope, String str, Voice voice, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: play");
            }
            speakingController.mo105364c(i3, type, coroutineScope, (i4 & 8) != 0 ? null : str, (i4 & 16) != 0 ? null : voice);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/reader/controllers/SpeakingController$Type;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public enum Type {
        Source,
        Translation,
        SecondSource;


        /* JADX INFO: renamed from: g */
        private static final /* synthetic */ EnumEntries f113194g = EnumEntriesKt.m151454a(m105366a());
    }

    /* JADX INFO: renamed from: a */
    StateFlow mo105362a();

    /* JADX INFO: renamed from: b */
    TTS mo105363b();

    /* JADX INFO: renamed from: c */
    void mo105364c(int absolutePosition, Type type, CoroutineScope coroutineScope, String text, Voice voice);

    void pause();
}
