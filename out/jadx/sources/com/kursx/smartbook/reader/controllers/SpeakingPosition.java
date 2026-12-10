package com.kursx.smartbook.reader.controllers;

import android.speech.tts.Voice;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJN\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u0013R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001f\u0010\u0013R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m150671d2 = {"Lcom/kursx/smartbook/reader/controllers/SpeakingPosition;", "", "", C14170v8.h.f104147L, "absolutePosition", "Lcom/kursx/smartbook/reader/controllers/SpeakingController$Type;", "type", "start", TtmlNode.END, "Landroid/speech/tts/Voice;", "voice", "<init>", "(IILcom/kursx/smartbook/reader/controllers/SpeakingController$Type;IILandroid/speech/tts/Voice;)V", "a", "(IILcom/kursx/smartbook/reader/controllers/SpeakingController$Type;IILandroid/speech/tts/Voice;)Lcom/kursx/smartbook/reader/controllers/SpeakingPosition;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "Lcom/kursx/smartbook/reader/controllers/SpeakingController$Type;", "g", "()Lcom/kursx/smartbook/reader/controllers/SpeakingController$Type;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "Landroid/speech/tts/Voice;", "getVoice", "()Landroid/speech/tts/Voice;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class SpeakingPosition {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final int position;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final int absolutePosition;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final SpeakingController.Type type;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final int start;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final int end;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final Voice voice;

    public SpeakingPosition(int i3, int i4, SpeakingController.Type type, int i5, int i6, Voice voice) {
        Intrinsics.m151744j(type, "type");
        this.position = i3;
        this.absolutePosition = i4;
        this.type = type;
        this.start = i5;
        this.end = i6;
        this.voice = voice;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ SpeakingPosition m105400b(SpeakingPosition speakingPosition, int i3, int i4, SpeakingController.Type type, int i5, int i6, Voice voice, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i3 = speakingPosition.position;
        }
        if ((i7 & 2) != 0) {
            i4 = speakingPosition.absolutePosition;
        }
        int i8 = i4;
        if ((i7 & 4) != 0) {
            type = speakingPosition.type;
        }
        SpeakingController.Type type2 = type;
        if ((i7 & 8) != 0) {
            i5 = speakingPosition.start;
        }
        int i9 = i5;
        if ((i7 & 16) != 0) {
            i6 = speakingPosition.end;
        }
        int i10 = i6;
        if ((i7 & 32) != 0) {
            voice = speakingPosition.voice;
        }
        return speakingPosition.m105401a(i3, i8, type2, i9, i10, voice);
    }

    /* JADX INFO: renamed from: a */
    public final SpeakingPosition m105401a(int position, int absolutePosition, SpeakingController.Type type, int start, int end, Voice voice) {
        Intrinsics.m151744j(type, "type");
        return new SpeakingPosition(position, absolutePosition, type, start, end, voice);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getAbsolutePosition() {
        return this.absolutePosition;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getEnd() {
        return this.end;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeakingPosition)) {
            return false;
        }
        SpeakingPosition speakingPosition = (SpeakingPosition) other;
        return this.position == speakingPosition.position && this.absolutePosition == speakingPosition.absolutePosition && this.type == speakingPosition.type && this.start == speakingPosition.start && this.end == speakingPosition.end && Intrinsics.m151739e(this.voice, speakingPosition.voice);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final SpeakingController.Type getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.position * 31) + this.absolutePosition) * 31) + this.type.hashCode()) * 31) + this.start) * 31) + this.end) * 31;
        Voice voice = this.voice;
        return iHashCode + (voice == null ? 0 : voice.hashCode());
    }

    public String toString() {
        return "SpeakingPosition(position=" + this.position + ", absolutePosition=" + this.absolutePosition + ", type=" + this.type + ", start=" + this.start + ", end=" + this.end + ", voice=" + this.voice + ")";
    }
}
