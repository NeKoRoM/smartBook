package com.mbridge.msdk.playercommon.exoplayer2.text.cea;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.MetadataChangeSet;
import com.google.protobuf.DescriptorProtos;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleOutputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.impl.C24020c9;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes12.dex */
public final class Cea608Decoder extends CeaDecoder {
    private static final int CC_FIELD_FLAG = 1;
    private static final byte CC_IMPLICIT_DATA_HEADER = -4;
    private static final int CC_MODE_PAINT_ON = 3;
    private static final int CC_MODE_POP_ON = 2;
    private static final int CC_MODE_ROLL_UP = 1;
    private static final int CC_MODE_UNKNOWN = 0;
    private static final int CC_TYPE_FLAG = 2;
    private static final int CC_VALID_608_ID = 4;
    private static final int CC_VALID_FLAG = 4;
    private static final byte CTRL_BACKSPACE = 33;
    private static final byte CTRL_CARRIAGE_RETURN = 45;
    private static final byte CTRL_DELETE_TO_END_OF_ROW = 36;
    private static final byte CTRL_END_OF_CAPTION = 47;
    private static final byte CTRL_ERASE_DISPLAYED_MEMORY = 44;
    private static final byte CTRL_ERASE_NON_DISPLAYED_MEMORY = 46;
    private static final byte CTRL_RESUME_CAPTION_LOADING = 32;
    private static final byte CTRL_RESUME_DIRECT_CAPTIONING = 41;
    private static final byte CTRL_ROLL_UP_CAPTIONS_2_ROWS = 37;
    private static final byte CTRL_ROLL_UP_CAPTIONS_3_ROWS = 38;
    private static final byte CTRL_ROLL_UP_CAPTIONS_4_ROWS = 39;
    private static final int DEFAULT_CAPTIONS_ROW_COUNT = 4;
    private static final int NTSC_CC_FIELD_1 = 0;
    private static final int NTSC_CC_FIELD_2 = 1;
    private static final int STYLE_ITALICS = 7;
    private static final int STYLE_UNCHANGED = 8;
    private int captionMode;
    private int captionRowCount;
    private List<Cue> cues;
    private List<Cue> lastCues;
    private final int packetLength;
    private byte repeatableControlCc1;
    private byte repeatableControlCc2;
    private boolean repeatableControlSet;
    private final int selectedField;
    private static final int[] ROW_INDICES = {11, 1, 3, 12, 14, 5, 7, 9};
    private static final int[] COLUMN_INDICES = {0, 4, 8, 12, 16, 20, 24, 28};
    private static final int[] STYLE_COLORS = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    private static final int[] BASIC_CHARACTER_SET = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, 97, 98, 99, 100, 101, 102, InterfaceC13347c3.d.b.f99513d, 104, 105, 106, 107, 108, InterfaceC13347c3.d.b.f99516g, InterfaceC13347c3.d.b.f99517h, InterfaceC13347c3.d.b.f99518i, InterfaceC13347c3.d.b.f99519j, 113, IronSourceConstants.FIRST_INSTANCE_RESULT, BuildConfig.API_LEVEL, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
    private static final int[] SPECIAL_CHARACTER_SET = {174, 176, PsExtractor.PRIVATE_STREAM_1, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    private static final int[] SPECIAL_ES_FR_CHARACTER_SET = {193, InterfaceC13347c3.c.b.f99503b, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, PsExtractor.AUDIO_STREAM, 194, 199, 200, InterfaceC13347c3.c.b.f99504c, InterfaceC13347c3.c.b.f99505d, 235, InterfaceC13347c3.c.b.f99508g, 207, 239, 212, 217, 249, 219, 171, 187};
    private static final int[] SPECIAL_PT_DE_CHARACTER_SET = {195, 227, InterfaceC13347c3.c.b.f99507f, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, WebSocketProtocol.PAYLOAD_SHORT, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    private final ParsableByteArray ccData = new ParsableByteArray();
    private final ArrayList<CueBuilder> cueBuilders = new ArrayList<>();
    private CueBuilder currentCueBuilder = new CueBuilder(0, 4);

    /* JADX INFO: loaded from: classes2.dex */
    private static class CueBuilder {
        private static final int BASE_ROW = 15;
        private static final int SCREEN_CHARWIDTH = 32;
        private int captionMode;
        private int captionRowCount;
        private int indent;
        private int row;
        private int tabOffset;
        private final List<CueStyle> cueStyles = new ArrayList();
        private final List<SpannableString> rolledUpCaptions = new ArrayList();
        private final StringBuilder captionStringBuilder = new StringBuilder();

        /* JADX INFO: loaded from: classes9.dex */
        private static class CueStyle {
            public int start;
            public final int style;
            public final boolean underline;

            public CueStyle(int i3, boolean z2, int i4) {
                this.style = i3;
                this.underline = z2;
                this.start = i4;
            }
        }

        public CueBuilder(int i3, int i4) {
            reset(i3);
            setCaptionRowCount(i4);
        }

        private static void setColorSpan(SpannableStringBuilder spannableStringBuilder, int i3, int i4, int i5) {
            if (i5 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i5), i3, i4, 33);
        }

        private static void setItalicSpan(SpannableStringBuilder spannableStringBuilder, int i3, int i4) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, 33);
        }

        private static void setUnderlineSpan(SpannableStringBuilder spannableStringBuilder, int i3, int i4) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, 33);
        }

        public void append(char c3) {
            this.captionStringBuilder.append(c3);
        }

        public void backspace() {
            int length = this.captionStringBuilder.length();
            if (length > 0) {
                this.captionStringBuilder.delete(length - 1, length);
                for (int size = this.cueStyles.size() - 1; size >= 0; size--) {
                    CueStyle cueStyle = this.cueStyles.get(size);
                    int i3 = cueStyle.start;
                    if (i3 != length) {
                        return;
                    }
                    cueStyle.start = i3 - 1;
                }
            }
        }

        public Cue build() {
            float f3;
            int i3;
            int i4;
            int i5;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i6 = 0; i6 < this.rolledUpCaptions.size(); i6++) {
                spannableStringBuilder.append((CharSequence) this.rolledUpCaptions.get(i6));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) buildSpannableString());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i7 = this.indent + this.tabOffset;
            int length = (32 - i7) - spannableStringBuilder.length();
            int i8 = i7 - length;
            if (this.captionMode == 2 && (Math.abs(i8) < 3 || length < 0)) {
                f3 = 0.5f;
                i3 = 1;
            } else if (this.captionMode != 2 || i8 <= 0) {
                f3 = ((i7 / 32.0f) * 0.8f) + 0.1f;
                i3 = 0;
            } else {
                f3 = (((32 - length) / 32.0f) * 0.8f) + 0.1f;
                i3 = 2;
            }
            if (this.captionMode == 1 || (i4 = this.row) > 7) {
                i4 = this.row - 17;
                i5 = 2;
            } else {
                i5 = 0;
            }
            return new Cue(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, i4, 1, i5, f3, i3, Float.MIN_VALUE);
        }

        public SpannableString buildSpannableString() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.captionStringBuilder);
            int length = spannableStringBuilder.length();
            int i3 = 0;
            int i4 = -1;
            int i5 = -1;
            int i6 = 0;
            int i7 = -1;
            int i8 = -1;
            boolean z2 = false;
            while (i3 < this.cueStyles.size()) {
                CueStyle cueStyle = this.cueStyles.get(i3);
                boolean z3 = cueStyle.underline;
                int i9 = cueStyle.style;
                if (i9 != 8) {
                    boolean z4 = i9 == 7;
                    if (i9 != 7) {
                        i8 = Cea608Decoder.STYLE_COLORS[i9];
                    }
                    z2 = z4;
                }
                int i10 = cueStyle.start;
                i3++;
                if (i10 != (i3 < this.cueStyles.size() ? this.cueStyles.get(i3).start : length)) {
                    if (i4 != -1 && !z3) {
                        setUnderlineSpan(spannableStringBuilder, i4, i10);
                        i4 = -1;
                    } else if (i4 == -1 && z3) {
                        i4 = i10;
                    }
                    if (i5 != -1 && !z2) {
                        setItalicSpan(spannableStringBuilder, i5, i10);
                        i5 = -1;
                    } else if (i5 == -1 && z2) {
                        i5 = i10;
                    }
                    if (i8 != i7) {
                        setColorSpan(spannableStringBuilder, i6, i10, i7);
                        i7 = i8;
                        i6 = i10;
                    }
                }
            }
            if (i4 != -1 && i4 != length) {
                setUnderlineSpan(spannableStringBuilder, i4, length);
            }
            if (i5 != -1 && i5 != length) {
                setItalicSpan(spannableStringBuilder, i5, length);
            }
            if (i6 != length) {
                setColorSpan(spannableStringBuilder, i6, length, i7);
            }
            return new SpannableString(spannableStringBuilder);
        }

        public int getRow() {
            return this.row;
        }

        public boolean isEmpty() {
            return this.cueStyles.isEmpty() && this.rolledUpCaptions.isEmpty() && this.captionStringBuilder.length() == 0;
        }

        public void reset(int i3) {
            this.captionMode = i3;
            this.cueStyles.clear();
            this.rolledUpCaptions.clear();
            this.captionStringBuilder.setLength(0);
            this.row = 15;
            this.indent = 0;
            this.tabOffset = 0;
        }

        public void rollUp() {
            this.rolledUpCaptions.add(buildSpannableString());
            this.captionStringBuilder.setLength(0);
            this.cueStyles.clear();
            int iMin = Math.min(this.captionRowCount, this.row);
            while (this.rolledUpCaptions.size() >= iMin) {
                this.rolledUpCaptions.remove(0);
            }
        }

        public void setCaptionRowCount(int i3) {
            this.captionRowCount = i3;
        }

        public void setIndent(int i3) {
            this.indent = i3;
        }

        public void setRow(int i3) {
            this.row = i3;
        }

        public void setStyle(int i3, boolean z2) {
            this.cueStyles.add(new CueStyle(i3, z2, this.captionStringBuilder.length()));
        }

        public void setTab(int i3) {
            this.tabOffset = i3;
        }

        public String toString() {
            return this.captionStringBuilder.toString();
        }
    }

    public Cea608Decoder(String str, int i3) {
        this.packetLength = MimeTypes.APPLICATION_MP4CEA608.equals(str) ? 2 : 3;
        if (i3 == 3 || i3 == 4) {
            this.selectedField = 2;
        } else {
            this.selectedField = 1;
        }
        setCaptionMode(0);
        resetCueBuilders();
    }

    private static char getChar(byte b3) {
        return (char) BASIC_CHARACTER_SET[(b3 & Ascii.DEL) - 32];
    }

    private List<Cue> getDisplayCues() {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < this.cueBuilders.size(); i3++) {
            Cue cueBuild = this.cueBuilders.get(i3).build();
            if (cueBuild != null) {
                arrayList.add(cueBuild);
            }
        }
        return arrayList;
    }

    private static char getExtendedEsFrChar(byte b3) {
        return (char) SPECIAL_ES_FR_CHARACTER_SET[b3 & Ascii.f52492US];
    }

    private static char getExtendedPtDeChar(byte b3) {
        return (char) SPECIAL_PT_DE_CHARACTER_SET[b3 & Ascii.f52492US];
    }

    private static char getSpecialChar(byte b3) {
        return (char) SPECIAL_CHARACTER_SET[b3 & Ascii.f52489SI];
    }

    private boolean handleCtrl(byte b3, byte b4) {
        boolean zIsRepeatable = isRepeatable(b3);
        if (zIsRepeatable) {
            if (this.repeatableControlSet && this.repeatableControlCc1 == b3 && this.repeatableControlCc2 == b4) {
                this.repeatableControlSet = false;
                return true;
            }
            this.repeatableControlSet = true;
            this.repeatableControlCc1 = b3;
            this.repeatableControlCc2 = b4;
        }
        if (isMidrowCtrlCode(b3, b4)) {
            handleMidrowCtrl(b4);
        } else if (isPreambleAddressCode(b3, b4)) {
            handlePreambleAddressCode(b3, b4);
        } else if (isTabCtrlCode(b3, b4)) {
            this.currentCueBuilder.setTab(b4 - 32);
        } else if (isMiscCode(b3, b4)) {
            handleMiscCode(b4);
        }
        return zIsRepeatable;
    }

    private void handleMidrowCtrl(byte b3) {
        this.currentCueBuilder.append(' ');
        this.currentCueBuilder.setStyle((b3 >> 1) & 7, (b3 & 1) == 1);
    }

    private void handleMiscCode(byte b3) {
        if (b3 == 32) {
            setCaptionMode(2);
            return;
        }
        if (b3 == 41) {
            setCaptionMode(3);
            return;
        }
        switch (b3) {
            case 37:
                setCaptionMode(1);
                setCaptionRowCount(2);
                break;
            case C24020c9.f164484K /* 38 */:
                setCaptionMode(1);
                setCaptionRowCount(3);
                break;
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                setCaptionMode(1);
                setCaptionRowCount(4);
                break;
            default:
                int i3 = this.captionMode;
                if (i3 != 0) {
                    if (b3 != 33) {
                        switch (b3) {
                            case 44:
                                this.cues = null;
                                if (i3 == 1 || i3 == 3) {
                                    resetCueBuilders();
                                }
                                break;
                            case 45:
                                if (i3 == 1 && !this.currentCueBuilder.isEmpty()) {
                                    this.currentCueBuilder.rollUp();
                                    break;
                                }
                                break;
                            case 46:
                                resetCueBuilders();
                                break;
                            case 47:
                                this.cues = getDisplayCues();
                                resetCueBuilders();
                                break;
                        }
                    } else {
                        this.currentCueBuilder.backspace();
                        break;
                    }
                }
                break;
        }
    }

    private void handlePreambleAddressCode(byte b3, byte b4) {
        int i3 = ROW_INDICES[b3 & 7];
        if ((b4 & 32) != 0) {
            i3++;
        }
        if (i3 != this.currentCueBuilder.getRow()) {
            if (this.captionMode != 1 && !this.currentCueBuilder.isEmpty()) {
                CueBuilder cueBuilder = new CueBuilder(this.captionMode, this.captionRowCount);
                this.currentCueBuilder = cueBuilder;
                this.cueBuilders.add(cueBuilder);
            }
            this.currentCueBuilder.setRow(i3);
        }
        boolean z2 = (b4 & Ascii.DLE) == 16;
        boolean z3 = (b4 & 1) == 1;
        int i4 = (b4 >> 1) & 7;
        this.currentCueBuilder.setStyle(z2 ? 8 : i4, z3);
        if (z2) {
            this.currentCueBuilder.setIndent(COLUMN_INDICES[i4]);
        }
    }

    private static boolean isMidrowCtrlCode(byte b3, byte b4) {
        return (b3 & 247) == 17 && (b4 & 240) == 32;
    }

    private static boolean isMiscCode(byte b3, byte b4) {
        return (b3 & 247) == 20 && (b4 & 240) == 32;
    }

    private static boolean isPreambleAddressCode(byte b3, byte b4) {
        return (b3 & 240) == 16 && (b4 & 192) == 64;
    }

    private static boolean isRepeatable(byte b3) {
        return (b3 & 240) == 16;
    }

    private static boolean isTabCtrlCode(byte b3, byte b4) {
        return (b3 & 247) == 23 && b4 >= 33 && b4 <= 35;
    }

    private void resetCueBuilders() {
        this.currentCueBuilder.reset(this.captionMode);
        this.cueBuilders.clear();
        this.cueBuilders.add(this.currentCueBuilder);
    }

    private void setCaptionMode(int i3) {
        int i4 = this.captionMode;
        if (i4 == i3) {
            return;
        }
        this.captionMode = i3;
        resetCueBuilders();
        if (i4 == 3 || i3 == 1 || i3 == 0) {
            this.cues = null;
        }
    }

    private void setCaptionRowCount(int i3) {
        this.captionRowCount = i3;
        this.currentCueBuilder.setCaptionRowCount(i3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder
    protected final Subtitle createSubtitle() {
        List<Cue> list = this.cues;
        this.lastCues = list;
        return new CeaSubtitle(list);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder
    protected final void decode(SubtitleInputBuffer subtitleInputBuffer) {
        int i3;
        this.ccData.reset(subtitleInputBuffer.data.array(), subtitleInputBuffer.data.limit());
        boolean z2 = false;
        boolean zHandleCtrl = false;
        while (true) {
            int iBytesLeft = this.ccData.bytesLeft();
            int i4 = this.packetLength;
            if (iBytesLeft < i4) {
                break;
            }
            byte unsignedByte = i4 == 2 ? CC_IMPLICIT_DATA_HEADER : (byte) this.ccData.readUnsignedByte();
            byte unsignedByte2 = (byte) (this.ccData.readUnsignedByte() & 127);
            byte unsignedByte3 = (byte) (this.ccData.readUnsignedByte() & 127);
            if ((unsignedByte & 6) == 4 && ((i3 = this.selectedField) != 1 || (unsignedByte & 1) == 0)) {
                if (i3 != 2 || (unsignedByte & 1) == 1) {
                    if (unsignedByte2 != 0 || unsignedByte3 != 0) {
                        if ((unsignedByte2 & 247) == 17 && (unsignedByte3 & 240) == 48) {
                            this.currentCueBuilder.append(getSpecialChar(unsignedByte3));
                        } else if ((unsignedByte2 & 246) == 18 && (unsignedByte3 & 224) == 32) {
                            this.currentCueBuilder.backspace();
                            if ((unsignedByte2 & 1) == 0) {
                                this.currentCueBuilder.append(getExtendedEsFrChar(unsignedByte3));
                            } else {
                                this.currentCueBuilder.append(getExtendedPtDeChar(unsignedByte3));
                            }
                        } else if ((unsignedByte2 & 224) == 0) {
                            zHandleCtrl = handleCtrl(unsignedByte2, unsignedByte3);
                        } else {
                            this.currentCueBuilder.append(getChar(unsignedByte2));
                            if ((unsignedByte3 & 224) != 0) {
                                this.currentCueBuilder.append(getChar(unsignedByte3));
                            }
                        }
                        z2 = true;
                    }
                }
            }
        }
        if (z2) {
            if (!zHandleCtrl) {
                this.repeatableControlSet = false;
            }
            int i5 = this.captionMode;
            if (i5 == 1 || i5 == 3) {
                this.cues = getDisplayCues();
            }
        }
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder, com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public final /* bridge */ /* synthetic */ SubtitleInputBuffer dequeueInputBuffer() throws SubtitleDecoderException {
        return super.dequeueInputBuffer();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder, com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public final /* bridge */ /* synthetic */ SubtitleOutputBuffer dequeueOutputBuffer() throws SubtitleDecoderException {
        return super.dequeueOutputBuffer();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder, com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public final void flush() {
        super.flush();
        this.cues = null;
        this.lastCues = null;
        setCaptionMode(0);
        setCaptionRowCount(4);
        resetCueBuilders();
        this.repeatableControlSet = false;
        this.repeatableControlCc1 = (byte) 0;
        this.repeatableControlCc2 = (byte) 0;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder, com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public final String getName() {
        return "Cea608Decoder";
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder
    protected final boolean isNewSubtitleDataAvailable() {
        return this.cues != this.lastCues;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder
    public final /* bridge */ /* synthetic */ void queueInputBuffer(SubtitleInputBuffer subtitleInputBuffer) throws SubtitleDecoderException {
        super.queueInputBuffer(subtitleInputBuffer);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder, com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public final void release() {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder, com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoder
    public final /* bridge */ /* synthetic */ void setPositionUs(long j3) {
        super.setPositionUs(j3);
    }
}
