package com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.api.Service;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.audio.Ac3Util;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ChunkIndex;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorsFactory;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.PositionHolder;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.LongArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.playercommon.exoplayer2.util.NalUnitUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.video.AvcConfig;
import com.mbridge.msdk.playercommon.exoplayer2.video.ColorInfo;
import com.mbridge.msdk.playercommon.exoplayer2.video.HevcConfig;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class MatroskaExtractor implements Extractor {
    private static final int BLOCK_STATE_DATA = 2;
    private static final int BLOCK_STATE_HEADER = 1;
    private static final int BLOCK_STATE_START = 0;
    private static final String CODEC_ID_AAC = "A_AAC";
    private static final String CODEC_ID_AC3 = "A_AC3";
    private static final String CODEC_ID_ACM = "A_MS/ACM";
    private static final String CODEC_ID_ASS = "S_TEXT/ASS";
    private static final String CODEC_ID_DTS = "A_DTS";
    private static final String CODEC_ID_DTS_EXPRESS = "A_DTS/EXPRESS";
    private static final String CODEC_ID_DTS_LOSSLESS = "A_DTS/LOSSLESS";
    private static final String CODEC_ID_DVBSUB = "S_DVBSUB";
    private static final String CODEC_ID_E_AC3 = "A_EAC3";
    private static final String CODEC_ID_FLAC = "A_FLAC";
    private static final String CODEC_ID_FOURCC = "V_MS/VFW/FOURCC";
    private static final String CODEC_ID_H264 = "V_MPEG4/ISO/AVC";
    private static final String CODEC_ID_H265 = "V_MPEGH/ISO/HEVC";
    private static final String CODEC_ID_MP2 = "A_MPEG/L2";
    private static final String CODEC_ID_MP3 = "A_MPEG/L3";
    private static final String CODEC_ID_MPEG2 = "V_MPEG2";
    private static final String CODEC_ID_MPEG4_AP = "V_MPEG4/ISO/AP";
    private static final String CODEC_ID_MPEG4_ASP = "V_MPEG4/ISO/ASP";
    private static final String CODEC_ID_MPEG4_SP = "V_MPEG4/ISO/SP";
    private static final String CODEC_ID_OPUS = "A_OPUS";
    private static final String CODEC_ID_PCM_INT_LIT = "A_PCM/INT/LIT";
    private static final String CODEC_ID_PGS = "S_HDMV/PGS";
    private static final String CODEC_ID_SUBRIP = "S_TEXT/UTF8";
    private static final String CODEC_ID_THEORA = "V_THEORA";
    private static final String CODEC_ID_TRUEHD = "A_TRUEHD";
    private static final String CODEC_ID_VOBSUB = "S_VOBSUB";
    private static final String CODEC_ID_VORBIS = "A_VORBIS";
    private static final String CODEC_ID_VP8 = "V_VP8";
    private static final String CODEC_ID_VP9 = "V_VP9";
    private static final String DOC_TYPE_MATROSKA = "matroska";
    private static final String DOC_TYPE_WEBM = "webm";
    private static final int ENCRYPTION_IV_SIZE = 8;
    public static final int FLAG_DISABLE_SEEK_FOR_CUES = 1;
    private static final int FOURCC_COMPRESSION_DIVX = 1482049860;
    private static final int FOURCC_COMPRESSION_VC1 = 826496599;
    private static final int ID_AUDIO = 225;
    private static final int ID_AUDIO_BIT_DEPTH = 25188;
    private static final int ID_BLOCK = 161;
    private static final int ID_BLOCK_DURATION = 155;
    private static final int ID_BLOCK_GROUP = 160;
    private static final int ID_CHANNELS = 159;
    private static final int ID_CLUSTER = 524531317;
    private static final int ID_CODEC_DELAY = 22186;
    private static final int ID_CODEC_ID = 134;
    private static final int ID_CODEC_PRIVATE = 25506;
    private static final int ID_COLOUR = 21936;
    private static final int ID_COLOUR_PRIMARIES = 21947;
    private static final int ID_COLOUR_RANGE = 21945;
    private static final int ID_COLOUR_TRANSFER = 21946;
    private static final int ID_CONTENT_COMPRESSION = 20532;
    private static final int ID_CONTENT_COMPRESSION_ALGORITHM = 16980;
    private static final int ID_CONTENT_COMPRESSION_SETTINGS = 16981;
    private static final int ID_CONTENT_ENCODING = 25152;
    private static final int ID_CONTENT_ENCODINGS = 28032;
    private static final int ID_CONTENT_ENCODING_ORDER = 20529;
    private static final int ID_CONTENT_ENCODING_SCOPE = 20530;
    private static final int ID_CONTENT_ENCRYPTION = 20533;
    private static final int ID_CONTENT_ENCRYPTION_AES_SETTINGS = 18407;
    private static final int ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE = 18408;
    private static final int ID_CONTENT_ENCRYPTION_ALGORITHM = 18401;
    private static final int ID_CONTENT_ENCRYPTION_KEY_ID = 18402;
    private static final int ID_CUES = 475249515;
    private static final int ID_CUE_CLUSTER_POSITION = 241;
    private static final int ID_CUE_POINT = 187;
    private static final int ID_CUE_TIME = 179;
    private static final int ID_CUE_TRACK_POSITIONS = 183;
    private static final int ID_DEFAULT_DURATION = 2352003;
    private static final int ID_DISPLAY_HEIGHT = 21690;
    private static final int ID_DISPLAY_UNIT = 21682;
    private static final int ID_DISPLAY_WIDTH = 21680;
    private static final int ID_DOC_TYPE = 17026;
    private static final int ID_DOC_TYPE_READ_VERSION = 17029;
    private static final int ID_DURATION = 17545;
    private static final int ID_EBML = 440786851;
    private static final int ID_EBML_READ_VERSION = 17143;
    private static final int ID_FLAG_DEFAULT = 136;
    private static final int ID_FLAG_FORCED = 21930;
    private static final int ID_INFO = 357149030;
    private static final int ID_LANGUAGE = 2274716;
    private static final int ID_LUMNINANCE_MAX = 21977;
    private static final int ID_LUMNINANCE_MIN = 21978;
    private static final int ID_MASTERING_METADATA = 21968;
    private static final int ID_MAX_CLL = 21948;
    private static final int ID_MAX_FALL = 21949;
    private static final int ID_PIXEL_HEIGHT = 186;
    private static final int ID_PIXEL_WIDTH = 176;
    private static final int ID_PRIMARY_B_CHROMATICITY_X = 21973;
    private static final int ID_PRIMARY_B_CHROMATICITY_Y = 21974;
    private static final int ID_PRIMARY_G_CHROMATICITY_X = 21971;
    private static final int ID_PRIMARY_G_CHROMATICITY_Y = 21972;
    private static final int ID_PRIMARY_R_CHROMATICITY_X = 21969;
    private static final int ID_PRIMARY_R_CHROMATICITY_Y = 21970;
    private static final int ID_PROJECTION = 30320;
    private static final int ID_PROJECTION_PRIVATE = 30322;
    private static final int ID_REFERENCE_BLOCK = 251;
    private static final int ID_SAMPLING_FREQUENCY = 181;
    private static final int ID_SEEK = 19899;
    private static final int ID_SEEK_HEAD = 290298740;
    private static final int ID_SEEK_ID = 21419;
    private static final int ID_SEEK_POSITION = 21420;
    private static final int ID_SEEK_PRE_ROLL = 22203;
    private static final int ID_SEGMENT = 408125543;
    private static final int ID_SEGMENT_INFO = 357149030;
    private static final int ID_SIMPLE_BLOCK = 163;
    private static final int ID_STEREO_MODE = 21432;
    private static final int ID_TIMECODE_SCALE = 2807729;
    private static final int ID_TIME_CODE = 231;
    private static final int ID_TRACKS = 374648427;
    private static final int ID_TRACK_ENTRY = 174;
    private static final int ID_TRACK_NUMBER = 215;
    private static final int ID_TRACK_TYPE = 131;
    private static final int ID_VIDEO = 224;
    private static final int ID_WHITE_POINT_CHROMATICITY_X = 21975;
    private static final int ID_WHITE_POINT_CHROMATICITY_Y = 21976;
    private static final int LACING_EBML = 3;
    private static final int LACING_FIXED_SIZE = 2;
    private static final int LACING_NONE = 0;
    private static final int LACING_XIPH = 1;
    private static final int OPUS_MAX_INPUT_SIZE = 5760;
    private static final int SSA_PREFIX_END_TIMECODE_OFFSET = 21;
    private static final String SSA_TIMECODE_FORMAT = "%01d:%02d:%02d:%02d";
    private static final long SSA_TIMECODE_LAST_VALUE_SCALING_FACTOR = 10000;
    private static final int SUBRIP_PREFIX_END_TIMECODE_OFFSET = 19;
    private static final String SUBRIP_TIMECODE_FORMAT = "%02d:%02d:%02d,%03d";
    private static final long SUBRIP_TIMECODE_LAST_VALUE_SCALING_FACTOR = 1000;
    private static final String TAG = "MatroskaExtractor";
    private static final int TRACK_TYPE_AUDIO = 2;
    private static final int UNSET_ENTRY_ID = -1;
    private static final int VORBIS_MAX_INPUT_SIZE = 8192;
    private static final int WAVE_FORMAT_EXTENSIBLE = 65534;
    private static final int WAVE_FORMAT_PCM = 1;
    private static final int WAVE_FORMAT_SIZE = 18;
    private long blockDurationUs;
    private int blockFlags;
    private int blockLacingSampleCount;
    private int blockLacingSampleIndex;
    private int[] blockLacingSampleSizes;
    private int blockState;
    private long blockTimeUs;
    private int blockTrackNumber;
    private int blockTrackNumberLength;
    private long clusterTimecodeUs;
    private LongArray cueClusterPositions;
    private LongArray cueTimesUs;
    private long cuesContentPosition;
    private Track currentTrack;
    private long durationTimecode;
    private long durationUs;
    private final ParsableByteArray encryptionInitializationVector;
    private final ParsableByteArray encryptionSubsampleData;
    private ByteBuffer encryptionSubsampleDataBuffer;
    private ExtractorOutput extractorOutput;
    private final ParsableByteArray nalLength;
    private final ParsableByteArray nalStartCode;
    private final EbmlReader reader;
    private int sampleBytesRead;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private boolean sampleEncodingHandled;
    private boolean sampleInitializationVectorRead;
    private int samplePartitionCount;
    private boolean samplePartitionCountRead;
    private boolean sampleRead;
    private boolean sampleSeenReferenceBlock;
    private byte sampleSignalByte;
    private boolean sampleSignalByteRead;
    private final ParsableByteArray sampleStrippedBytes;
    private final ParsableByteArray scratch;
    private int seekEntryId;
    private final ParsableByteArray seekEntryIdBytes;
    private long seekEntryPosition;
    private boolean seekForCues;
    private final boolean seekForCuesEnabled;
    private long seekPositionAfterBuildingCues;
    private boolean seenClusterPositionForCurrentCuePoint;
    private long segmentContentPosition;
    private long segmentContentSize;
    private boolean sentSeekMap;
    private final ParsableByteArray subtitleSample;
    private long timecodeScale;
    private final SparseArray<Track> tracks;
    private final VarintReader varintReader;
    private final ParsableByteArray vorbisNumPageSamples;
    public static final ExtractorsFactory FACTORY = new ExtractorsFactory() { // from class: com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.MatroskaExtractor.1
        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return new Extractor[]{new MatroskaExtractor()};
        }
    };
    private static final byte[] SUBRIP_PREFIX = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] SUBRIP_TIMECODE_EMPTY = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
    private static final byte[] SSA_DIALOGUE_FORMAT = Util.getUtf8Bytes("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    private static final byte[] SSA_PREFIX = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    private static final byte[] SSA_TIMECODE_EMPTY = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
    private static final UUID WAVE_SUBFORMAT_PCM = new UUID(72057594037932032L, -9223371306706625679L);

    /* JADX INFO: loaded from: classes11.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    /* JADX INFO: loaded from: classes11.dex */
    private final class InnerEbmlReaderOutput implements EbmlReaderOutput {
        private InnerEbmlReaderOutput() {
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.EbmlReaderOutput
        public final void binaryElement(int i3, int i4, ExtractorInput extractorInput) throws InterruptedException, IOException {
            MatroskaExtractor.this.binaryElement(i3, i4, extractorInput);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.EbmlReaderOutput
        public final void endMasterElement(int i3) throws ParserException {
            MatroskaExtractor.this.endMasterElement(i3);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.EbmlReaderOutput
        public final void floatElement(int i3, double d3) throws ParserException {
            MatroskaExtractor.this.floatElement(i3, d3);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.EbmlReaderOutput
        public final int getElementType(int i3) {
            switch (i3) {
                case MatroskaExtractor.ID_TRACK_TYPE /* 131 */:
                case MatroskaExtractor.ID_FLAG_DEFAULT /* 136 */:
                case MatroskaExtractor.ID_BLOCK_DURATION /* 155 */:
                case MatroskaExtractor.ID_CHANNELS /* 159 */:
                case MatroskaExtractor.ID_PIXEL_WIDTH /* 176 */:
                case MatroskaExtractor.ID_CUE_TIME /* 179 */:
                case MatroskaExtractor.ID_PIXEL_HEIGHT /* 186 */:
                case MatroskaExtractor.ID_TRACK_NUMBER /* 215 */:
                case MatroskaExtractor.ID_TIME_CODE /* 231 */:
                case MatroskaExtractor.ID_CUE_CLUSTER_POSITION /* 241 */:
                case MatroskaExtractor.ID_REFERENCE_BLOCK /* 251 */:
                case MatroskaExtractor.ID_CONTENT_COMPRESSION_ALGORITHM /* 16980 */:
                case MatroskaExtractor.ID_DOC_TYPE_READ_VERSION /* 17029 */:
                case MatroskaExtractor.ID_EBML_READ_VERSION /* 17143 */:
                case MatroskaExtractor.ID_CONTENT_ENCRYPTION_ALGORITHM /* 18401 */:
                case MatroskaExtractor.ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE /* 18408 */:
                case MatroskaExtractor.ID_CONTENT_ENCODING_ORDER /* 20529 */:
                case MatroskaExtractor.ID_CONTENT_ENCODING_SCOPE /* 20530 */:
                case MatroskaExtractor.ID_SEEK_POSITION /* 21420 */:
                case MatroskaExtractor.ID_STEREO_MODE /* 21432 */:
                case MatroskaExtractor.ID_DISPLAY_WIDTH /* 21680 */:
                case MatroskaExtractor.ID_DISPLAY_UNIT /* 21682 */:
                case MatroskaExtractor.ID_DISPLAY_HEIGHT /* 21690 */:
                case MatroskaExtractor.ID_FLAG_FORCED /* 21930 */:
                case MatroskaExtractor.ID_COLOUR_RANGE /* 21945 */:
                case MatroskaExtractor.ID_COLOUR_TRANSFER /* 21946 */:
                case MatroskaExtractor.ID_COLOUR_PRIMARIES /* 21947 */:
                case MatroskaExtractor.ID_MAX_CLL /* 21948 */:
                case MatroskaExtractor.ID_MAX_FALL /* 21949 */:
                case MatroskaExtractor.ID_CODEC_DELAY /* 22186 */:
                case MatroskaExtractor.ID_SEEK_PRE_ROLL /* 22203 */:
                case MatroskaExtractor.ID_AUDIO_BIT_DEPTH /* 25188 */:
                case MatroskaExtractor.ID_DEFAULT_DURATION /* 2352003 */:
                case MatroskaExtractor.ID_TIMECODE_SCALE /* 2807729 */:
                    return 2;
                case 134:
                case MatroskaExtractor.ID_DOC_TYPE /* 17026 */:
                case MatroskaExtractor.ID_LANGUAGE /* 2274716 */:
                    return 3;
                case MatroskaExtractor.ID_BLOCK_GROUP /* 160 */:
                case MatroskaExtractor.ID_TRACK_ENTRY /* 174 */:
                case MatroskaExtractor.ID_CUE_TRACK_POSITIONS /* 183 */:
                case MatroskaExtractor.ID_CUE_POINT /* 187 */:
                case 224:
                case MatroskaExtractor.ID_AUDIO /* 225 */:
                case MatroskaExtractor.ID_CONTENT_ENCRYPTION_AES_SETTINGS /* 18407 */:
                case MatroskaExtractor.ID_SEEK /* 19899 */:
                case MatroskaExtractor.ID_CONTENT_COMPRESSION /* 20532 */:
                case MatroskaExtractor.ID_CONTENT_ENCRYPTION /* 20533 */:
                case MatroskaExtractor.ID_COLOUR /* 21936 */:
                case MatroskaExtractor.ID_MASTERING_METADATA /* 21968 */:
                case MatroskaExtractor.ID_CONTENT_ENCODING /* 25152 */:
                case MatroskaExtractor.ID_CONTENT_ENCODINGS /* 28032 */:
                case MatroskaExtractor.ID_PROJECTION /* 30320 */:
                case MatroskaExtractor.ID_SEEK_HEAD /* 290298740 */:
                case 357149030:
                case MatroskaExtractor.ID_TRACKS /* 374648427 */:
                case MatroskaExtractor.ID_SEGMENT /* 408125543 */:
                case MatroskaExtractor.ID_EBML /* 440786851 */:
                case MatroskaExtractor.ID_CUES /* 475249515 */:
                case MatroskaExtractor.ID_CLUSTER /* 524531317 */:
                    return 1;
                case MatroskaExtractor.ID_BLOCK /* 161 */:
                case MatroskaExtractor.ID_SIMPLE_BLOCK /* 163 */:
                case MatroskaExtractor.ID_CONTENT_COMPRESSION_SETTINGS /* 16981 */:
                case MatroskaExtractor.ID_CONTENT_ENCRYPTION_KEY_ID /* 18402 */:
                case MatroskaExtractor.ID_SEEK_ID /* 21419 */:
                case MatroskaExtractor.ID_CODEC_PRIVATE /* 25506 */:
                case MatroskaExtractor.ID_PROJECTION_PRIVATE /* 30322 */:
                    return 4;
                case MatroskaExtractor.ID_SAMPLING_FREQUENCY /* 181 */:
                case MatroskaExtractor.ID_DURATION /* 17545 */:
                case MatroskaExtractor.ID_PRIMARY_R_CHROMATICITY_X /* 21969 */:
                case MatroskaExtractor.ID_PRIMARY_R_CHROMATICITY_Y /* 21970 */:
                case MatroskaExtractor.ID_PRIMARY_G_CHROMATICITY_X /* 21971 */:
                case MatroskaExtractor.ID_PRIMARY_G_CHROMATICITY_Y /* 21972 */:
                case MatroskaExtractor.ID_PRIMARY_B_CHROMATICITY_X /* 21973 */:
                case MatroskaExtractor.ID_PRIMARY_B_CHROMATICITY_Y /* 21974 */:
                case MatroskaExtractor.ID_WHITE_POINT_CHROMATICITY_X /* 21975 */:
                case MatroskaExtractor.ID_WHITE_POINT_CHROMATICITY_Y /* 21976 */:
                case MatroskaExtractor.ID_LUMNINANCE_MAX /* 21977 */:
                case MatroskaExtractor.ID_LUMNINANCE_MIN /* 21978 */:
                    return 5;
                default:
                    return 0;
            }
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.EbmlReaderOutput
        public final void integerElement(int i3, long j3) throws ParserException {
            MatroskaExtractor.this.integerElement(i3, j3);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.EbmlReaderOutput
        public final boolean isLevel1Element(int i3) {
            return i3 == 357149030 || i3 == MatroskaExtractor.ID_CLUSTER || i3 == MatroskaExtractor.ID_CUES || i3 == MatroskaExtractor.ID_TRACKS;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.EbmlReaderOutput
        public final void startMasterElement(int i3, long j3, long j4) throws ParserException {
            MatroskaExtractor.this.startMasterElement(i3, j3, j4);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.EbmlReaderOutput
        public final void stringElement(int i3, String str) throws ParserException {
            MatroskaExtractor.this.stringElement(i3, str);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class Track {
        private static final int DEFAULT_MAX_CLL = 1000;
        private static final int DEFAULT_MAX_FALL = 200;
        private static final int DISPLAY_UNIT_PIXELS = 0;
        private static final int MAX_CHROMATICITY = 50000;
        public int audioBitDepth;
        public int channelCount;
        public long codecDelayNs;
        public String codecId;
        public byte[] codecPrivate;
        public int colorRange;
        public int colorSpace;
        public int colorTransfer;
        public TrackOutput.CryptoData cryptoData;
        public int defaultSampleDurationNs;
        public int displayHeight;
        public int displayUnit;
        public int displayWidth;
        public DrmInitData drmInitData;
        public boolean flagDefault;
        public boolean flagForced;
        public boolean hasColorInfo;
        public boolean hasContentEncryption;
        public int height;
        private String language;
        public int maxContentLuminance;
        public int maxFrameAverageLuminance;
        public float maxMasteringLuminance;
        public float minMasteringLuminance;
        public int nalUnitLengthFieldLength;
        public int number;
        public TrackOutput output;
        public float primaryBChromaticityX;
        public float primaryBChromaticityY;
        public float primaryGChromaticityX;
        public float primaryGChromaticityY;
        public float primaryRChromaticityX;
        public float primaryRChromaticityY;
        public byte[] projectionData;
        public int sampleRate;
        public byte[] sampleStrippedBytes;
        public long seekPreRollNs;
        public int stereoMode;

        @Nullable
        public TrueHdSampleRechunker trueHdSampleRechunker;
        public int type;
        public float whitePointChromaticityX;
        public float whitePointChromaticityY;
        public int width;

        private Track() {
            this.width = -1;
            this.height = -1;
            this.displayWidth = -1;
            this.displayHeight = -1;
            this.displayUnit = 0;
            this.projectionData = null;
            this.stereoMode = -1;
            this.hasColorInfo = false;
            this.colorSpace = -1;
            this.colorTransfer = -1;
            this.colorRange = -1;
            this.maxContentLuminance = 1000;
            this.maxFrameAverageLuminance = 200;
            this.primaryRChromaticityX = -1.0f;
            this.primaryRChromaticityY = -1.0f;
            this.primaryGChromaticityX = -1.0f;
            this.primaryGChromaticityY = -1.0f;
            this.primaryBChromaticityX = -1.0f;
            this.primaryBChromaticityY = -1.0f;
            this.whitePointChromaticityX = -1.0f;
            this.whitePointChromaticityY = -1.0f;
            this.maxMasteringLuminance = -1.0f;
            this.minMasteringLuminance = -1.0f;
            this.channelCount = 1;
            this.audioBitDepth = -1;
            this.sampleRate = 8000;
            this.codecDelayNs = 0L;
            this.seekPreRollNs = 0L;
            this.flagDefault = true;
            this.language = "eng";
        }

        private byte[] getHdrStaticInfo() {
            if (this.primaryRChromaticityX == -1.0f || this.primaryRChromaticityY == -1.0f || this.primaryGChromaticityX == -1.0f || this.primaryGChromaticityY == -1.0f || this.primaryBChromaticityX == -1.0f || this.primaryBChromaticityY == -1.0f || this.whitePointChromaticityX == -1.0f || this.whitePointChromaticityY == -1.0f || this.maxMasteringLuminance == -1.0f || this.minMasteringLuminance == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.put((byte) 0);
            byteBufferWrap.putShort((short) ((this.primaryRChromaticityX * 50000.0f) + 0.5f));
            byteBufferWrap.putShort((short) ((this.primaryRChromaticityY * 50000.0f) + 0.5f));
            byteBufferWrap.putShort((short) ((this.primaryGChromaticityX * 50000.0f) + 0.5f));
            byteBufferWrap.putShort((short) ((this.primaryGChromaticityY * 50000.0f) + 0.5f));
            byteBufferWrap.putShort((short) ((this.primaryBChromaticityX * 50000.0f) + 0.5f));
            byteBufferWrap.putShort((short) ((this.primaryBChromaticityY * 50000.0f) + 0.5f));
            byteBufferWrap.putShort((short) ((this.whitePointChromaticityX * 50000.0f) + 0.5f));
            byteBufferWrap.putShort((short) ((this.whitePointChromaticityY * 50000.0f) + 0.5f));
            byteBufferWrap.putShort((short) (this.maxMasteringLuminance + 0.5f));
            byteBufferWrap.putShort((short) (this.minMasteringLuminance + 0.5f));
            byteBufferWrap.putShort((short) this.maxContentLuminance);
            byteBufferWrap.putShort((short) this.maxFrameAverageLuminance);
            return bArr;
        }

        private static Pair<String, List<byte[]>> parseFourCcPrivate(ParsableByteArray parsableByteArray) throws ParserException {
            try {
                parsableByteArray.skipBytes(16);
                long littleEndianUnsignedInt = parsableByteArray.readLittleEndianUnsignedInt();
                if (littleEndianUnsignedInt == 1482049860) {
                    return new Pair<>(MimeTypes.VIDEO_H263, null);
                }
                if (littleEndianUnsignedInt != 826496599) {
                    Log.w(MatroskaExtractor.TAG, "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair<>(MimeTypes.VIDEO_UNKNOWN, null);
                }
                byte[] bArr = parsableByteArray.data;
                for (int position = parsableByteArray.getPosition() + 20; position < bArr.length - 4; position++) {
                    if (bArr[position] == 0 && bArr[position + 1] == 0 && bArr[position + 2] == 1 && bArr[position + 3] == 15) {
                        return new Pair<>(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(bArr, position, bArr.length)));
                    }
                }
                throw new ParserException("Failed to find FourCC VC1 initialization data");
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing FourCC private data");
            }
        }

        private static boolean parseMsAcmCodecPrivate(ParsableByteArray parsableByteArray) throws ParserException {
            try {
                int littleEndianUnsignedShort = parsableByteArray.readLittleEndianUnsignedShort();
                if (littleEndianUnsignedShort == 1) {
                    return true;
                }
                if (littleEndianUnsignedShort != MatroskaExtractor.WAVE_FORMAT_EXTENSIBLE) {
                    return false;
                }
                parsableByteArray.setPosition(24);
                return parsableByteArray.readLong() == MatroskaExtractor.WAVE_SUBFORMAT_PCM.getMostSignificantBits() && parsableByteArray.readLong() == MatroskaExtractor.WAVE_SUBFORMAT_PCM.getLeastSignificantBits();
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing MS/ACM codec private");
            }
        }

        private static List<byte[]> parseVorbisCodecPrivate(byte[] bArr) throws ParserException {
            int i3;
            int i4;
            try {
                if (bArr[0] != 2) {
                    throw new ParserException("Error parsing vorbis codec private");
                }
                int i5 = 1;
                int i6 = 0;
                while (true) {
                    i3 = bArr[i5];
                    if (i3 != -1) {
                        break;
                    }
                    i6 += 255;
                    i5++;
                }
                int i7 = i5 + 1;
                int i8 = i6 + i3;
                int i9 = 0;
                while (true) {
                    i4 = bArr[i7];
                    if (i4 != -1) {
                        break;
                    }
                    i9 += 255;
                    i7++;
                }
                int i10 = i7 + 1;
                int i11 = i9 + i4;
                if (bArr[i10] != 1) {
                    throw new ParserException("Error parsing vorbis codec private");
                }
                byte[] bArr2 = new byte[i8];
                System.arraycopy(bArr, i10, bArr2, 0, i8);
                int i12 = i10 + i8;
                if (bArr[i12] != 3) {
                    throw new ParserException("Error parsing vorbis codec private");
                }
                int i13 = i12 + i11;
                if (bArr[i13] != 5) {
                    throw new ParserException("Error parsing vorbis codec private");
                }
                byte[] bArr3 = new byte[bArr.length - i13];
                System.arraycopy(bArr, i13, bArr3, 0, bArr.length - i13);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing vorbis codec private");
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:172:0x0354  */
        /* JADX WARN: Code duplicated, block: B:175:0x035c  */
        /* JADX WARN: Code duplicated, block: B:176:0x0382  */
        /* JADX WARN: Code duplicated, block: B:178:0x0388  */
        /* JADX WARN: Code duplicated, block: B:180:0x038c  */
        /* JADX WARN: Code duplicated, block: B:182:0x0391  */
        /* JADX WARN: Code duplicated, block: B:185:0x0399  */
        /* JADX WARN: Code duplicated, block: B:187:0x039e  */
        /* JADX WARN: Code duplicated, block: B:190:0x03a3  */
        /* JADX WARN: Code duplicated, block: B:193:0x03b5  */
        /* JADX WARN: Code duplicated, block: B:196:0x03bd  */
        /* JADX WARN: Code duplicated, block: B:197:0x03cf  */
        /* JADX WARN: Code duplicated, block: B:199:0x03fc  */
        /* JADX WARN: Code duplicated, block: B:201:0x0402  */
        /* JADX WARN: Code duplicated, block: B:203:0x0411  */
        /* JADX WARN: Code duplicated, block: B:205:0x0417  */
        /* JADX WARN: Code duplicated, block: B:206:0x044b  */
        /* JADX WARN: Code duplicated, block: B:208:0x0451  */
        /* JADX WARN: Code duplicated, block: B:4:0x0028  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final void initializeOutput(ExtractorOutput extractorOutput, int i3) throws ParserException {
            byte b3;
            int i4;
            List<byte[]> listSingletonList;
            int i5;
            int i6;
            int i7;
            Format formatCreateImageSampleFormat;
            int i8;
            int i9;
            float f3;
            ColorInfo colorInfo;
            int i10;
            int i11;
            int i12;
            String str = this.codecId;
            str.hashCode();
            String str2 = MimeTypes.AUDIO_RAW;
            switch (str.hashCode()) {
                case -2095576542:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_MPEG4_AP)) {
                        b3 = -1;
                    } else {
                        b3 = 0;
                    }
                    break;
                case -2095575984:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_MPEG4_SP)) {
                        b3 = -1;
                    } else {
                        b3 = 1;
                    }
                    break;
                case -1985379776:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_ACM)) {
                        b3 = -1;
                    } else {
                        b3 = 2;
                    }
                    break;
                case -1784763192:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_TRUEHD)) {
                        b3 = -1;
                    } else {
                        b3 = 3;
                    }
                    break;
                case -1730367663:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_VORBIS)) {
                        b3 = -1;
                    } else {
                        b3 = 4;
                    }
                    break;
                case -1482641358:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_MP2)) {
                        b3 = -1;
                    } else {
                        b3 = 5;
                    }
                    break;
                case -1482641357:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_MP3)) {
                        b3 = -1;
                    } else {
                        b3 = 6;
                    }
                    break;
                case -1373388978:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_FOURCC)) {
                        b3 = -1;
                    } else {
                        b3 = 7;
                    }
                    break;
                case -933872740:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_DVBSUB)) {
                        b3 = -1;
                    } else {
                        b3 = 8;
                    }
                    break;
                case -538363189:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_MPEG4_ASP)) {
                        b3 = -1;
                    } else {
                        b3 = 9;
                    }
                    break;
                case -538363109:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_H264)) {
                        b3 = -1;
                    } else {
                        b3 = 10;
                    }
                    break;
                case -425012669:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_VOBSUB)) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52493VT;
                    }
                    break;
                case -356037306:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_DTS_LOSSLESS)) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52482FF;
                    }
                    break;
                case 62923557:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_AAC)) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52480CR;
                    }
                    break;
                case 62923603:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_AC3)) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52490SO;
                    }
                    break;
                case 62927045:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_DTS)) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52489SI;
                    }
                    break;
                case 82338133:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_VP8)) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.DLE;
                    }
                    break;
                case 82338134:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_VP9)) {
                        b3 = -1;
                    } else {
                        b3 = 17;
                    }
                    break;
                case 99146302:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_PGS)) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.DC2;
                    }
                    break;
                case 444813526:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_THEORA)) {
                        b3 = -1;
                    } else {
                        b3 = 19;
                    }
                    break;
                case 542569478:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_DTS_EXPRESS)) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.DC4;
                    }
                    break;
                case 725957860:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_PCM_INT_LIT)) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.NAK;
                    }
                    break;
                case 738597099:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_ASS)) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.SYN;
                    }
                    break;
                case 855502857:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_H265)) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.ETB;
                    }
                    break;
                case 1422270023:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_SUBRIP)) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.CAN;
                    }
                    break;
                case 1809237540:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_MPEG2)) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52481EM;
                    }
                    break;
                case 1950749482:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_E_AC3)) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.SUB;
                    }
                    break;
                case 1950789798:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_FLAC)) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.ESC;
                    }
                    break;
                case 1951062397:
                    if (!str.equals(MatroskaExtractor.CODEC_ID_OPUS)) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52483FS;
                    }
                    break;
                default:
                    b3 = -1;
                    break;
            }
            switch (b3) {
                case 0:
                case 1:
                case 9:
                    i4 = 1;
                    byte[] bArr = this.codecPrivate;
                    listSingletonList = bArr == null ? null : Collections.singletonList(bArr);
                    str2 = MimeTypes.VIDEO_MP4V;
                    i5 = -1;
                    i6 = -1;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    } else if (MimeTypes.isVideo(str2)) {
                        if (this.displayUnit == 0) {
                            i11 = this.displayWidth;
                            i8 = -1;
                            if (i11 == -1) {
                                i11 = this.width;
                            }
                            this.displayWidth = i11;
                            i12 = this.displayHeight;
                            if (i12 == -1) {
                                i12 = this.height;
                            }
                            this.displayHeight = i12;
                        } else {
                            i8 = -1;
                        }
                        i9 = this.displayWidth;
                        if (i9 != i8 || (i10 = this.displayHeight) == i8) {
                            f3 = -1.0f;
                        } else {
                            f3 = (this.height * i9) / (this.width * i10);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                        i4 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                        } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                            ArrayList arrayList = new ArrayList(2);
                            arrayList.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                            arrayList.add(this.codecPrivate);
                            formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList);
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str2) && !MimeTypes.APPLICATION_PGS.equals(str2) && !MimeTypes.APPLICATION_DVBSUBS.equals(str2)) {
                                throw new ParserException("Unexpected MIME type.");
                            }
                            formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                        }
                        i4 = 3;
                    }
                    TrackOutput trackOutputTrack = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack;
                    trackOutputTrack.format(formatCreateImageSampleFormat);
                    return;
                case 2:
                    i4 = 1;
                    if (parseMsAcmCodecPrivate(new ParsableByteArray(this.codecPrivate))) {
                        int pcmEncoding = Util.getPcmEncoding(this.audioBitDepth);
                        if (pcmEncoding == 0) {
                            Log.w(MatroskaExtractor.TAG, "Unsupported PCM bit depth: " + this.audioBitDepth + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                        } else {
                            i5 = pcmEncoding;
                            listSingletonList = null;
                        }
                        i6 = -1;
                        i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                        if (MimeTypes.isAudio(str2)) {
                            if (MimeTypes.isVideo(str2)) {
                                if (this.displayUnit == 0) {
                                    i11 = this.displayWidth;
                                    i8 = -1;
                                    if (i11 == -1) {
                                        i11 = this.width;
                                    }
                                    this.displayWidth = i11;
                                    i12 = this.displayHeight;
                                    if (i12 == -1) {
                                        i12 = this.height;
                                    }
                                    this.displayHeight = i12;
                                } else {
                                    i8 = -1;
                                }
                                i9 = this.displayWidth;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (this.hasColorInfo) {
                                    colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                                } else {
                                    colorInfo = null;
                                }
                                formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                                i4 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                    formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                                } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                    ArrayList arrayList2 = new ArrayList(2);
                                    arrayList2.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                    arrayList2.add(this.codecPrivate);
                                    formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList2);
                                } else {
                                    if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                    }
                                    formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                                }
                                i4 = 3;
                            }
                            break;
                        } else {
                            formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                        }
                        TrackOutput trackOutputTrack2 = extractorOutput.track(this.number, i4);
                        this.output = trackOutputTrack2;
                        trackOutputTrack2.format(formatCreateImageSampleFormat);
                        return;
                    }
                    Log.w(MatroskaExtractor.TAG, "Non-PCM MS/ACM is unsupported. Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                    str2 = MimeTypes.AUDIO_UNKNOWN;
                    listSingletonList = null;
                    i5 = -1;
                    i6 = -1;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList3 = new ArrayList(2);
                                arrayList3.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList3.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList3);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack3 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack3;
                    trackOutputTrack3.format(formatCreateImageSampleFormat);
                    return;
                case 3:
                    i4 = 1;
                    this.trueHdSampleRechunker = new TrueHdSampleRechunker();
                    str2 = MimeTypes.AUDIO_TRUEHD;
                    listSingletonList = null;
                    i5 = -1;
                    i6 = -1;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList4 = new ArrayList(2);
                                arrayList4.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList4.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList4);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack4 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack4;
                    trackOutputTrack4.format(formatCreateImageSampleFormat);
                    return;
                case 4:
                    i4 = 1;
                    listSingletonList = parseVorbisCodecPrivate(this.codecPrivate);
                    str2 = MimeTypes.AUDIO_VORBIS;
                    i5 = -1;
                    i6 = 8192;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList5 = new ArrayList(2);
                                arrayList5.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList5.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList5);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack5 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack5;
                    trackOutputTrack5.format(formatCreateImageSampleFormat);
                    return;
                case 5:
                    i4 = 1;
                    str2 = MimeTypes.AUDIO_MPEG_L2;
                    listSingletonList = null;
                    i5 = -1;
                    i6 = 4096;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList6 = new ArrayList(2);
                                arrayList6.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList6.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList6);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack6 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack6;
                    trackOutputTrack6.format(formatCreateImageSampleFormat);
                    return;
                case 6:
                    i4 = 1;
                    str2 = MimeTypes.AUDIO_MPEG;
                    listSingletonList = null;
                    i5 = -1;
                    i6 = 4096;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList7 = new ArrayList(2);
                                arrayList7.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList7.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList7);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack7 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack7;
                    trackOutputTrack7.format(formatCreateImageSampleFormat);
                    return;
                case 7:
                    i4 = 1;
                    Pair<String, List<byte[]>> fourCcPrivate = parseFourCcPrivate(new ParsableByteArray(this.codecPrivate));
                    str2 = (String) fourCcPrivate.first;
                    listSingletonList = (List) fourCcPrivate.second;
                    i5 = -1;
                    i6 = -1;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList8 = new ArrayList(2);
                                arrayList8.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList8.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList8);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack8 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack8;
                    trackOutputTrack8.format(formatCreateImageSampleFormat);
                    return;
                case 8:
                    byte[] bArr2 = this.codecPrivate;
                    i4 = 1;
                    listSingletonList = Collections.singletonList(new byte[]{bArr2[0], bArr2[1], bArr2[2], bArr2[3]});
                    str2 = MimeTypes.APPLICATION_DVBSUBS;
                    i5 = -1;
                    i6 = -1;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList9 = new ArrayList(2);
                                arrayList9.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList9.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList9);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack9 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack9;
                    trackOutputTrack9.format(formatCreateImageSampleFormat);
                    return;
                case 10:
                    AvcConfig avcConfig = AvcConfig.parse(new ParsableByteArray(this.codecPrivate));
                    listSingletonList = avcConfig.initializationData;
                    this.nalUnitLengthFieldLength = avcConfig.nalUnitLengthFieldLength;
                    str2 = "video/avc";
                    i4 = 1;
                    i5 = -1;
                    i6 = -1;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList10 = new ArrayList(2);
                                arrayList10.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList10.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList10);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack10 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack10;
                    trackOutputTrack10.format(formatCreateImageSampleFormat);
                    return;
                case 11:
                    listSingletonList = Collections.singletonList(this.codecPrivate);
                    str2 = MimeTypes.APPLICATION_VOBSUB;
                    i4 = 1;
                    i5 = -1;
                    i6 = -1;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList11 = new ArrayList(2);
                                arrayList11.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList11.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList11);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack11 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack11;
                    trackOutputTrack11.format(formatCreateImageSampleFormat);
                    return;
                case 12:
                    str2 = MimeTypes.AUDIO_DTS_HD;
                    listSingletonList = null;
                    i4 = 1;
                    i5 = -1;
                    i6 = -1;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList12 = new ArrayList(2);
                                arrayList12.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList12.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList12);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack12 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack12;
                    trackOutputTrack12.format(formatCreateImageSampleFormat);
                    return;
                case 13:
                    listSingletonList = Collections.singletonList(this.codecPrivate);
                    str2 = MimeTypes.AUDIO_AAC;
                    i4 = 1;
                    i5 = -1;
                    i6 = -1;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList13 = new ArrayList(2);
                                arrayList13.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList13.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList13);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack13 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack13;
                    trackOutputTrack13.format(formatCreateImageSampleFormat);
                    return;
                case 14:
                    str2 = MimeTypes.AUDIO_AC3;
                    listSingletonList = null;
                    i4 = 1;
                    i5 = -1;
                    i6 = -1;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList14 = new ArrayList(2);
                                arrayList14.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList14.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList14);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack14 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack14;
                    trackOutputTrack14.format(formatCreateImageSampleFormat);
                    return;
                case 15:
                case 20:
                    str2 = MimeTypes.AUDIO_DTS;
                    listSingletonList = null;
                    i4 = 1;
                    i5 = -1;
                    i6 = -1;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList15 = new ArrayList(2);
                                arrayList15.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList15.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList15);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack15 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack15;
                    trackOutputTrack15.format(formatCreateImageSampleFormat);
                    return;
                case 16:
                    str2 = MimeTypes.VIDEO_VP8;
                    listSingletonList = null;
                    i4 = 1;
                    i5 = -1;
                    i6 = -1;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList16 = new ArrayList(2);
                                arrayList16.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList16.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList16);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack16 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack16;
                    trackOutputTrack16.format(formatCreateImageSampleFormat);
                    return;
                case 17:
                    str2 = MimeTypes.VIDEO_VP9;
                    listSingletonList = null;
                    i4 = 1;
                    i5 = -1;
                    i6 = -1;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList17 = new ArrayList(2);
                                arrayList17.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList17.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList17);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack17 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack17;
                    trackOutputTrack17.format(formatCreateImageSampleFormat);
                    return;
                case 18:
                    str2 = MimeTypes.APPLICATION_PGS;
                    listSingletonList = null;
                    i4 = 1;
                    i5 = -1;
                    i6 = -1;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList18 = new ArrayList(2);
                                arrayList18.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList18.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList18);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack18 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack18;
                    trackOutputTrack18.format(formatCreateImageSampleFormat);
                    return;
                case 19:
                    str2 = MimeTypes.VIDEO_UNKNOWN;
                    listSingletonList = null;
                    i4 = 1;
                    i5 = -1;
                    i6 = -1;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList19 = new ArrayList(2);
                                arrayList19.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList19.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList19);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack19 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack19;
                    trackOutputTrack19.format(formatCreateImageSampleFormat);
                    return;
                case 21:
                    int pcmEncoding2 = Util.getPcmEncoding(this.audioBitDepth);
                    if (pcmEncoding2 == 0) {
                        Log.w(MatroskaExtractor.TAG, "Unsupported PCM bit depth: " + this.audioBitDepth + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                        str2 = MimeTypes.AUDIO_UNKNOWN;
                        listSingletonList = null;
                        i4 = 1;
                        i5 = -1;
                    } else {
                        i5 = pcmEncoding2;
                        listSingletonList = null;
                        i4 = 1;
                    }
                    i6 = -1;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList110 = new ArrayList(2);
                                arrayList110.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList110.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList110);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack110 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack110;
                    trackOutputTrack110.format(formatCreateImageSampleFormat);
                    return;
                case 22:
                    str2 = MimeTypes.TEXT_SSA;
                    listSingletonList = null;
                    i4 = 1;
                    i5 = -1;
                    i6 = -1;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList111 = new ArrayList(2);
                                arrayList111.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList111.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList111);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack111 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack111;
                    trackOutputTrack111.format(formatCreateImageSampleFormat);
                    return;
                case 23:
                    HevcConfig hevcConfig = HevcConfig.parse(new ParsableByteArray(this.codecPrivate));
                    listSingletonList = hevcConfig.initializationData;
                    this.nalUnitLengthFieldLength = hevcConfig.nalUnitLengthFieldLength;
                    str2 = "video/hevc";
                    i4 = 1;
                    i5 = -1;
                    i6 = -1;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList112 = new ArrayList(2);
                                arrayList112.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList112.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList112);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack112 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack112;
                    trackOutputTrack112.format(formatCreateImageSampleFormat);
                    return;
                case 24:
                    str2 = MimeTypes.APPLICATION_SUBRIP;
                    listSingletonList = null;
                    i4 = 1;
                    i5 = -1;
                    i6 = -1;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList113 = new ArrayList(2);
                                arrayList113.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList113.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList113);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack113 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack113;
                    trackOutputTrack113.format(formatCreateImageSampleFormat);
                    return;
                case 25:
                    str2 = MimeTypes.VIDEO_MPEG2;
                    listSingletonList = null;
                    i4 = 1;
                    i5 = -1;
                    i6 = -1;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList114 = new ArrayList(2);
                                arrayList114.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList114.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList114);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack114 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack114;
                    trackOutputTrack114.format(formatCreateImageSampleFormat);
                    return;
                case 26:
                    str2 = MimeTypes.AUDIO_E_AC3;
                    listSingletonList = null;
                    i4 = 1;
                    i5 = -1;
                    i6 = -1;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList115 = new ArrayList(2);
                                arrayList115.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList115.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList115);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack115 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack115;
                    trackOutputTrack115.format(formatCreateImageSampleFormat);
                    return;
                case 27:
                    listSingletonList = Collections.singletonList(this.codecPrivate);
                    str2 = MimeTypes.AUDIO_FLAC;
                    i4 = 1;
                    i5 = -1;
                    i6 = -1;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList116 = new ArrayList(2);
                                arrayList116.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList116.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList116);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack116 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack116;
                    trackOutputTrack116.format(formatCreateImageSampleFormat);
                    return;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    listSingletonList = new ArrayList<>(3);
                    listSingletonList.add(this.codecPrivate);
                    listSingletonList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(this.codecDelayNs).array());
                    listSingletonList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(this.seekPreRollNs).array());
                    str2 = MimeTypes.AUDIO_OPUS;
                    i4 = 1;
                    i5 = -1;
                    i6 = MatroskaExtractor.OPUS_MAX_INPUT_SIZE;
                    i7 = (this.flagDefault ? 1 : 0) | (this.flagForced ? 2 : 0);
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i11 = this.displayWidth;
                                i8 = -1;
                                if (i11 == -1) {
                                    i11 = this.width;
                                }
                                this.displayWidth = i11;
                                i12 = this.displayHeight;
                                if (i12 == -1) {
                                    i12 = this.height;
                                }
                                this.displayHeight = i12;
                            } else {
                                i8 = -1;
                            }
                            i9 = this.displayWidth;
                            if (i9 != i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.width, this.height, -1.0f, listSingletonList, -1, f3, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i4 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, i7, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                                ArrayList arrayList117 = new ArrayList(2);
                                arrayList117.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList117.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i3), str2, null, -1, i7, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList117);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i3), str2, null, -1, i7, listSingletonList, this.language, this.drmInitData);
                            }
                            i4 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i3), str2, null, -1, i6, this.channelCount, this.sampleRate, i5, listSingletonList, this.drmInitData, i7, this.language);
                    }
                    TrackOutput trackOutputTrack117 = extractorOutput.track(this.number, i4);
                    this.output = trackOutputTrack117;
                    trackOutputTrack117.format(formatCreateImageSampleFormat);
                    return;
                default:
                    throw new ParserException("Unrecognized codec identifier.");
            }
        }

        public final void outputPendingSampleMetadata() {
            TrueHdSampleRechunker trueHdSampleRechunker = this.trueHdSampleRechunker;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.outputPendingSampleMetadata(this);
            }
        }

        public final void reset() {
            TrueHdSampleRechunker trueHdSampleRechunker = this.trueHdSampleRechunker;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.reset();
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class TrueHdSampleRechunker {
        private int blockFlags;
        private int chunkSize;
        private boolean foundSyncframe;
        private int sampleCount;
        private final byte[] syncframePrefix = new byte[10];
        private long timeUs;

        public final void outputPendingSampleMetadata(Track track) {
            if (!this.foundSyncframe || this.sampleCount <= 0) {
                return;
            }
            track.output.sampleMetadata(this.timeUs, this.blockFlags, this.chunkSize, 0, track.cryptoData);
            this.sampleCount = 0;
        }

        public final void reset() {
            this.foundSyncframe = false;
        }

        public final void sampleMetadata(Track track, long j3) {
            if (this.foundSyncframe) {
                int i3 = this.sampleCount;
                int i4 = i3 + 1;
                this.sampleCount = i4;
                if (i3 == 0) {
                    this.timeUs = j3;
                }
                if (i4 < 16) {
                    return;
                }
                track.output.sampleMetadata(this.timeUs, this.blockFlags, this.chunkSize, 0, track.cryptoData);
                this.sampleCount = 0;
            }
        }

        public final void startSample(ExtractorInput extractorInput, int i3, int i4) throws InterruptedException, IOException {
            if (!this.foundSyncframe) {
                extractorInput.peekFully(this.syncframePrefix, 0, 10);
                extractorInput.resetPeekPosition();
                if (Ac3Util.parseTrueHdSyncframeAudioSampleCount(this.syncframePrefix) == -1) {
                    return;
                }
                this.foundSyncframe = true;
                this.sampleCount = 0;
            }
            if (this.sampleCount == 0) {
                this.blockFlags = i3;
                this.chunkSize = 0;
            }
            this.chunkSize += i4;
        }
    }

    public MatroskaExtractor() {
        this(0);
    }

    public MatroskaExtractor(int i3) {
        this(new DefaultEbmlReader(), i3);
    }

    MatroskaExtractor(EbmlReader ebmlReader, int i3) {
        this.segmentContentPosition = -1L;
        this.timecodeScale = C16907C.TIME_UNSET;
        this.durationTimecode = C16907C.TIME_UNSET;
        this.durationUs = C16907C.TIME_UNSET;
        this.cuesContentPosition = -1L;
        this.seekPositionAfterBuildingCues = -1L;
        this.clusterTimecodeUs = C16907C.TIME_UNSET;
        this.reader = ebmlReader;
        ebmlReader.init(new InnerEbmlReaderOutput());
        this.seekForCuesEnabled = (i3 & 1) == 0;
        this.varintReader = new VarintReader();
        this.tracks = new SparseArray<>();
        this.scratch = new ParsableByteArray(4);
        this.vorbisNumPageSamples = new ParsableByteArray(ByteBuffer.allocate(4).putInt(-1).array());
        this.seekEntryIdBytes = new ParsableByteArray(4);
        this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
        this.nalLength = new ParsableByteArray(4);
        this.sampleStrippedBytes = new ParsableByteArray();
        this.subtitleSample = new ParsableByteArray();
        this.encryptionInitializationVector = new ParsableByteArray(8);
        this.encryptionSubsampleData = new ParsableByteArray();
    }

    private SeekMap buildSeekMap() {
        LongArray longArray;
        LongArray longArray2;
        if (this.segmentContentPosition == -1 || this.durationUs == C16907C.TIME_UNSET || (longArray = this.cueTimesUs) == null || longArray.size() == 0 || (longArray2 = this.cueClusterPositions) == null || longArray2.size() != this.cueTimesUs.size()) {
            this.cueTimesUs = null;
            this.cueClusterPositions = null;
            return new SeekMap.Unseekable(this.durationUs);
        }
        int size = this.cueTimesUs.size();
        int[] iArr = new int[size];
        long[] jArr = new long[size];
        long[] jArr2 = new long[size];
        long[] jArr3 = new long[size];
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            jArr3[i4] = this.cueTimesUs.get(i4);
            jArr[i4] = this.segmentContentPosition + this.cueClusterPositions.get(i4);
        }
        while (true) {
            int i5 = size - 1;
            if (i3 >= i5) {
                iArr[i5] = (int) ((this.segmentContentPosition + this.segmentContentSize) - jArr[i5]);
                jArr2[i5] = this.durationUs - jArr3[i5];
                this.cueTimesUs = null;
                this.cueClusterPositions = null;
                return new ChunkIndex(iArr, jArr, jArr2, jArr3);
            }
            int i6 = i3 + 1;
            iArr[i3] = (int) (jArr[i6] - jArr[i3]);
            jArr2[i3] = jArr3[i6] - jArr3[i3];
            i3 = i6;
        }
    }

    private void commitSampleToOutput(Track track, long j3) {
        TrueHdSampleRechunker trueHdSampleRechunker = track.trueHdSampleRechunker;
        if (trueHdSampleRechunker != null) {
            trueHdSampleRechunker.sampleMetadata(track, j3);
        } else {
            if (CODEC_ID_SUBRIP.equals(track.codecId)) {
                commitSubtitleSample(track, SUBRIP_TIMECODE_FORMAT, 19, 1000L, SUBRIP_TIMECODE_EMPTY);
            } else if (CODEC_ID_ASS.equals(track.codecId)) {
                commitSubtitleSample(track, SSA_TIMECODE_FORMAT, 21, SSA_TIMECODE_LAST_VALUE_SCALING_FACTOR, SSA_TIMECODE_EMPTY);
            }
            track.output.sampleMetadata(j3, this.blockFlags, this.sampleBytesWritten, 0, track.cryptoData);
        }
        this.sampleRead = true;
        resetSample();
    }

    private void commitSubtitleSample(Track track, String str, int i3, long j3, byte[] bArr) {
        setSampleDuration(this.subtitleSample.data, this.blockDurationUs, str, i3, j3, bArr);
        TrackOutput trackOutput = track.output;
        ParsableByteArray parsableByteArray = this.subtitleSample;
        trackOutput.sampleData(parsableByteArray, parsableByteArray.limit());
        this.sampleBytesWritten += this.subtitleSample.limit();
    }

    private static int[] ensureArrayCapacity(int[] iArr, int i3) {
        if (iArr == null) {
            return new int[i3];
        }
        return iArr.length >= i3 ? iArr : new int[Math.max(iArr.length * 2, i3)];
    }

    private static boolean isCodecSupported(String str) {
        return CODEC_ID_VP8.equals(str) || CODEC_ID_VP9.equals(str) || CODEC_ID_MPEG2.equals(str) || CODEC_ID_MPEG4_SP.equals(str) || CODEC_ID_MPEG4_ASP.equals(str) || CODEC_ID_MPEG4_AP.equals(str) || CODEC_ID_H264.equals(str) || CODEC_ID_H265.equals(str) || CODEC_ID_FOURCC.equals(str) || CODEC_ID_THEORA.equals(str) || CODEC_ID_OPUS.equals(str) || CODEC_ID_VORBIS.equals(str) || CODEC_ID_AAC.equals(str) || CODEC_ID_MP2.equals(str) || CODEC_ID_MP3.equals(str) || CODEC_ID_AC3.equals(str) || CODEC_ID_E_AC3.equals(str) || CODEC_ID_TRUEHD.equals(str) || CODEC_ID_DTS.equals(str) || CODEC_ID_DTS_EXPRESS.equals(str) || CODEC_ID_DTS_LOSSLESS.equals(str) || CODEC_ID_FLAC.equals(str) || CODEC_ID_ACM.equals(str) || CODEC_ID_PCM_INT_LIT.equals(str) || CODEC_ID_SUBRIP.equals(str) || CODEC_ID_ASS.equals(str) || CODEC_ID_VOBSUB.equals(str) || CODEC_ID_PGS.equals(str) || CODEC_ID_DVBSUB.equals(str);
    }

    private boolean maybeSeekForCues(PositionHolder positionHolder, long j3) {
        if (this.seekForCues) {
            this.seekPositionAfterBuildingCues = j3;
            positionHolder.position = this.cuesContentPosition;
            this.seekForCues = false;
            return true;
        }
        if (this.sentSeekMap) {
            long j4 = this.seekPositionAfterBuildingCues;
            if (j4 != -1) {
                positionHolder.position = j4;
                this.seekPositionAfterBuildingCues = -1L;
                return true;
            }
        }
        return false;
    }

    private void readScratch(ExtractorInput extractorInput, int i3) throws InterruptedException, IOException {
        if (this.scratch.limit() >= i3) {
            return;
        }
        if (this.scratch.capacity() < i3) {
            ParsableByteArray parsableByteArray = this.scratch;
            byte[] bArr = parsableByteArray.data;
            parsableByteArray.reset(Arrays.copyOf(bArr, Math.max(bArr.length * 2, i3)), this.scratch.limit());
        }
        ParsableByteArray parsableByteArray2 = this.scratch;
        extractorInput.readFully(parsableByteArray2.data, parsableByteArray2.limit(), i3 - this.scratch.limit());
        this.scratch.setLimit(i3);
    }

    private int readToOutput(ExtractorInput extractorInput, TrackOutput trackOutput, int i3) throws InterruptedException, IOException {
        int iSampleData;
        int iBytesLeft = this.sampleStrippedBytes.bytesLeft();
        if (iBytesLeft > 0) {
            iSampleData = Math.min(i3, iBytesLeft);
            trackOutput.sampleData(this.sampleStrippedBytes, iSampleData);
        } else {
            iSampleData = trackOutput.sampleData(extractorInput, i3, false);
        }
        this.sampleBytesRead += iSampleData;
        this.sampleBytesWritten += iSampleData;
        return iSampleData;
    }

    private void readToTarget(ExtractorInput extractorInput, byte[] bArr, int i3, int i4) throws InterruptedException, IOException {
        int iMin = Math.min(i4, this.sampleStrippedBytes.bytesLeft());
        extractorInput.readFully(bArr, i3 + iMin, i4 - iMin);
        if (iMin > 0) {
            this.sampleStrippedBytes.readBytes(bArr, i3, iMin);
        }
        this.sampleBytesRead += i4;
    }

    private void resetSample() {
        this.sampleBytesRead = 0;
        this.sampleBytesWritten = 0;
        this.sampleCurrentNalBytesRemaining = 0;
        this.sampleEncodingHandled = false;
        this.sampleSignalByteRead = false;
        this.samplePartitionCountRead = false;
        this.samplePartitionCount = 0;
        this.sampleSignalByte = (byte) 0;
        this.sampleInitializationVectorRead = false;
        this.sampleStrippedBytes.reset();
    }

    private long scaleTimecodeToUs(long j3) throws ParserException {
        long j4 = this.timecodeScale;
        if (j4 != C16907C.TIME_UNSET) {
            return Util.scaleLargeTimestamp(j3, j4, 1000L);
        }
        throw new ParserException("Can't scale timecode prior to timecodeScale being set.");
    }

    private static void setSampleDuration(byte[] bArr, long j3, String str, int i3, long j4, byte[] bArr2) {
        byte[] utf8Bytes;
        byte[] bArr3;
        if (j3 == C16907C.TIME_UNSET) {
            utf8Bytes = bArr2;
            bArr3 = utf8Bytes;
        } else {
            int i4 = (int) (j3 / 3600000000L);
            long j5 = j3 - (((long) (i4 * 3600)) * 1000000);
            int i5 = (int) (j5 / 60000000);
            long j6 = j5 - (((long) (i5 * 60)) * 1000000);
            int i6 = (int) (j6 / 1000000);
            utf8Bytes = Util.getUtf8Bytes(String.format(Locale.US, str, Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf((int) ((j6 - (((long) i6) * 1000000)) / j4))));
            bArr3 = bArr2;
        }
        System.arraycopy(utf8Bytes, 0, bArr, i3, bArr3.length);
    }

    private void writeSampleData(ExtractorInput extractorInput, Track track, int i3) throws InterruptedException, IOException {
        int i4;
        if (CODEC_ID_SUBRIP.equals(track.codecId)) {
            writeSubtitleSampleData(extractorInput, SUBRIP_PREFIX, i3);
            return;
        }
        if (CODEC_ID_ASS.equals(track.codecId)) {
            writeSubtitleSampleData(extractorInput, SSA_PREFIX, i3);
            return;
        }
        TrackOutput trackOutput = track.output;
        if (!this.sampleEncodingHandled) {
            if (track.hasContentEncryption) {
                this.blockFlags &= -1073741825;
                if (!this.sampleSignalByteRead) {
                    extractorInput.readFully(this.scratch.data, 0, 1);
                    this.sampleBytesRead++;
                    byte b3 = this.scratch.data[0];
                    if ((b3 & 128) == 128) {
                        throw new ParserException("Extension bit is set in signal byte");
                    }
                    this.sampleSignalByte = b3;
                    this.sampleSignalByteRead = true;
                }
                byte b4 = this.sampleSignalByte;
                if ((b4 & 1) == 1) {
                    boolean z2 = (b4 & 2) == 2;
                    this.blockFlags |= 1073741824;
                    if (!this.sampleInitializationVectorRead) {
                        extractorInput.readFully(this.encryptionInitializationVector.data, 0, 8);
                        this.sampleBytesRead += 8;
                        this.sampleInitializationVectorRead = true;
                        ParsableByteArray parsableByteArray = this.scratch;
                        parsableByteArray.data[0] = (byte) ((z2 ? 128 : 0) | 8);
                        parsableByteArray.setPosition(0);
                        trackOutput.sampleData(this.scratch, 1);
                        this.sampleBytesWritten++;
                        this.encryptionInitializationVector.setPosition(0);
                        trackOutput.sampleData(this.encryptionInitializationVector, 8);
                        this.sampleBytesWritten += 8;
                    }
                    if (z2) {
                        if (!this.samplePartitionCountRead) {
                            extractorInput.readFully(this.scratch.data, 0, 1);
                            this.sampleBytesRead++;
                            this.scratch.setPosition(0);
                            this.samplePartitionCount = this.scratch.readUnsignedByte();
                            this.samplePartitionCountRead = true;
                        }
                        int i5 = this.samplePartitionCount * 4;
                        this.scratch.reset(i5);
                        extractorInput.readFully(this.scratch.data, 0, i5);
                        this.sampleBytesRead += i5;
                        short s2 = (short) ((this.samplePartitionCount / 2) + 1);
                        int i6 = (s2 * 6) + 2;
                        ByteBuffer byteBuffer = this.encryptionSubsampleDataBuffer;
                        if (byteBuffer == null || byteBuffer.capacity() < i6) {
                            this.encryptionSubsampleDataBuffer = ByteBuffer.allocate(i6);
                        }
                        this.encryptionSubsampleDataBuffer.position(0);
                        this.encryptionSubsampleDataBuffer.putShort(s2);
                        int i7 = 0;
                        int i8 = 0;
                        while (true) {
                            i4 = this.samplePartitionCount;
                            if (i7 >= i4) {
                                break;
                            }
                            int unsignedIntToInt = this.scratch.readUnsignedIntToInt();
                            if (i7 % 2 == 0) {
                                this.encryptionSubsampleDataBuffer.putShort((short) (unsignedIntToInt - i8));
                            } else {
                                this.encryptionSubsampleDataBuffer.putInt(unsignedIntToInt - i8);
                            }
                            i7++;
                            i8 = unsignedIntToInt;
                        }
                        int i9 = (i3 - this.sampleBytesRead) - i8;
                        if (i4 % 2 == 1) {
                            this.encryptionSubsampleDataBuffer.putInt(i9);
                        } else {
                            this.encryptionSubsampleDataBuffer.putShort((short) i9);
                            this.encryptionSubsampleDataBuffer.putInt(0);
                        }
                        this.encryptionSubsampleData.reset(this.encryptionSubsampleDataBuffer.array(), i6);
                        trackOutput.sampleData(this.encryptionSubsampleData, i6);
                        this.sampleBytesWritten += i6;
                    }
                }
            } else {
                byte[] bArr = track.sampleStrippedBytes;
                if (bArr != null) {
                    this.sampleStrippedBytes.reset(bArr, bArr.length);
                }
            }
            this.sampleEncodingHandled = true;
        }
        int iLimit = i3 + this.sampleStrippedBytes.limit();
        if (!CODEC_ID_H264.equals(track.codecId) && !CODEC_ID_H265.equals(track.codecId)) {
            if (track.trueHdSampleRechunker != null) {
                Assertions.checkState(this.sampleStrippedBytes.limit() == 0);
                track.trueHdSampleRechunker.startSample(extractorInput, this.blockFlags, iLimit);
            }
            while (true) {
                int i10 = this.sampleBytesRead;
                if (i10 >= iLimit) {
                    break;
                } else {
                    readToOutput(extractorInput, trackOutput, iLimit - i10);
                }
            }
        } else {
            byte[] bArr2 = this.nalLength.data;
            bArr2[0] = 0;
            bArr2[1] = 0;
            bArr2[2] = 0;
            int i11 = track.nalUnitLengthFieldLength;
            int i12 = 4 - i11;
            while (this.sampleBytesRead < iLimit) {
                int i13 = this.sampleCurrentNalBytesRemaining;
                if (i13 == 0) {
                    readToTarget(extractorInput, bArr2, i12, i11);
                    this.nalLength.setPosition(0);
                    this.sampleCurrentNalBytesRemaining = this.nalLength.readUnsignedIntToInt();
                    this.nalStartCode.setPosition(0);
                    trackOutput.sampleData(this.nalStartCode, 4);
                    this.sampleBytesWritten += 4;
                } else {
                    this.sampleCurrentNalBytesRemaining = i13 - readToOutput(extractorInput, trackOutput, i13);
                }
            }
        }
        if (CODEC_ID_VORBIS.equals(track.codecId)) {
            this.vorbisNumPageSamples.setPosition(0);
            trackOutput.sampleData(this.vorbisNumPageSamples, 4);
            this.sampleBytesWritten += 4;
        }
    }

    private void writeSubtitleSampleData(ExtractorInput extractorInput, byte[] bArr, int i3) throws InterruptedException, IOException {
        int length = bArr.length + i3;
        if (this.subtitleSample.capacity() < length) {
            this.subtitleSample.data = Arrays.copyOf(bArr, length + i3);
        } else {
            System.arraycopy(bArr, 0, this.subtitleSample.data, 0, bArr.length);
        }
        extractorInput.readFully(this.subtitleSample.data, bArr.length, i3);
        this.subtitleSample.reset(length);
    }

    final void binaryElement(int i3, int i4, ExtractorInput extractorInput) throws InterruptedException, IOException {
        long j3;
        int i5;
        int i6;
        int i7;
        int i8 = 1;
        int i9 = 0;
        if (i3 != ID_BLOCK && i3 != ID_SIMPLE_BLOCK) {
            if (i3 == ID_CONTENT_COMPRESSION_SETTINGS) {
                byte[] bArr = new byte[i4];
                this.currentTrack.sampleStrippedBytes = bArr;
                extractorInput.readFully(bArr, 0, i4);
                return;
            }
            if (i3 == ID_CONTENT_ENCRYPTION_KEY_ID) {
                byte[] bArr2 = new byte[i4];
                extractorInput.readFully(bArr2, 0, i4);
                this.currentTrack.cryptoData = new TrackOutput.CryptoData(1, bArr2, 0, 0);
                return;
            }
            if (i3 == ID_SEEK_ID) {
                Arrays.fill(this.seekEntryIdBytes.data, (byte) 0);
                extractorInput.readFully(this.seekEntryIdBytes.data, 4 - i4, i4);
                this.seekEntryIdBytes.setPosition(0);
                this.seekEntryId = (int) this.seekEntryIdBytes.readUnsignedInt();
                return;
            }
            if (i3 == ID_CODEC_PRIVATE) {
                byte[] bArr3 = new byte[i4];
                this.currentTrack.codecPrivate = bArr3;
                extractorInput.readFully(bArr3, 0, i4);
                return;
            } else if (i3 == ID_PROJECTION_PRIVATE) {
                byte[] bArr4 = new byte[i4];
                this.currentTrack.projectionData = bArr4;
                extractorInput.readFully(bArr4, 0, i4);
                return;
            } else {
                throw new ParserException("Unexpected id: " + i3);
            }
        }
        if (this.blockState == 0) {
            this.blockTrackNumber = (int) this.varintReader.readUnsignedVarint(extractorInput, false, true, 8);
            this.blockTrackNumberLength = this.varintReader.getLastLength();
            this.blockDurationUs = C16907C.TIME_UNSET;
            this.blockState = 1;
            this.scratch.reset();
        }
        Track track = this.tracks.get(this.blockTrackNumber);
        if (track == null) {
            extractorInput.skipFully(i4 - this.blockTrackNumberLength);
            this.blockState = 0;
            return;
        }
        if (this.blockState == 1) {
            readScratch(extractorInput, 3);
            int i10 = (this.scratch.data[2] & 6) >> 1;
            byte b3 = 255;
            if (i10 == 0) {
                this.blockLacingSampleCount = 1;
                int[] iArrEnsureArrayCapacity = ensureArrayCapacity(this.blockLacingSampleSizes, 1);
                this.blockLacingSampleSizes = iArrEnsureArrayCapacity;
                iArrEnsureArrayCapacity[0] = (i4 - this.blockTrackNumberLength) - 3;
            } else {
                if (i3 != ID_SIMPLE_BLOCK) {
                    throw new ParserException("Lacing only supported in SimpleBlocks.");
                }
                int i11 = 4;
                readScratch(extractorInput, 4);
                int i12 = (this.scratch.data[3] & 255) + 1;
                this.blockLacingSampleCount = i12;
                int[] iArrEnsureArrayCapacity2 = ensureArrayCapacity(this.blockLacingSampleSizes, i12);
                this.blockLacingSampleSizes = iArrEnsureArrayCapacity2;
                if (i10 == 2) {
                    int i13 = (i4 - this.blockTrackNumberLength) - 4;
                    int i14 = this.blockLacingSampleCount;
                    Arrays.fill(iArrEnsureArrayCapacity2, 0, i14, i13 / i14);
                } else if (i10 == 1) {
                    int i15 = 0;
                    int i16 = 0;
                    while (true) {
                        i5 = this.blockLacingSampleCount;
                        if (i15 >= i5 - 1) {
                            break;
                        }
                        this.blockLacingSampleSizes[i15] = 0;
                        while (true) {
                            i6 = i11 + 1;
                            readScratch(extractorInput, i6);
                            int i17 = this.scratch.data[i11] & 255;
                            int[] iArr = this.blockLacingSampleSizes;
                            i7 = iArr[i15] + i17;
                            iArr[i15] = i7;
                            if (i17 != 255) {
                                break;
                            } else {
                                i11 = i6;
                            }
                        }
                        i16 += i7;
                        i15++;
                        i11 = i6;
                    }
                    this.blockLacingSampleSizes[i5 - 1] = ((i4 - this.blockTrackNumberLength) - i11) - i16;
                } else {
                    if (i10 != 3) {
                        throw new ParserException("Unexpected lacing value: " + i10);
                    }
                    int i18 = 0;
                    int i19 = 0;
                    while (true) {
                        int i20 = this.blockLacingSampleCount;
                        if (i18 >= i20 - 1) {
                            i8 = 1;
                            this.blockLacingSampleSizes[i20 - 1] = ((i4 - this.blockTrackNumberLength) - i11) - i19;
                            break;
                        }
                        this.blockLacingSampleSizes[i18] = i9;
                        int i21 = i11 + 1;
                        readScratch(extractorInput, i21);
                        if (this.scratch.data[i11] == 0) {
                            throw new ParserException("No valid varint length mask found");
                        }
                        int i22 = 0;
                        while (true) {
                            if (i22 >= 8) {
                                j3 = 0;
                                break;
                            }
                            int i23 = i8 << (7 - i22);
                            if ((this.scratch.data[i11] & i23) != 0) {
                                i21 += i22;
                                readScratch(extractorInput, i21);
                                j3 = (~i23) & this.scratch.data[i11] & b3;
                                int i24 = i11 + 1;
                                while (i24 < i21) {
                                    j3 = (j3 << 8) | ((long) (this.scratch.data[i24] & b3));
                                    i24++;
                                    b3 = 255;
                                }
                                if (i18 <= 0) {
                                    break;
                                }
                                j3 -= (1 << ((i22 * 7) + 6)) - 1;
                                break;
                            }
                            i22++;
                            i8 = 1;
                            b3 = 255;
                        }
                        i11 = i21;
                        if (j3 < -2147483648L || j3 > 2147483647L) {
                            throw new ParserException("EBML lacing sample size out of range.");
                        }
                        int i25 = (int) j3;
                        int[] iArr2 = this.blockLacingSampleSizes;
                        if (i18 != 0) {
                            i25 += iArr2[i18 - 1];
                        }
                        iArr2[i18] = i25;
                        i19 += i25;
                        i18++;
                        i8 = 1;
                        i9 = 0;
                        b3 = 255;
                    }
                }
            }
            byte[] bArr5 = this.scratch.data;
            this.blockTimeUs = this.clusterTimecodeUs + scaleTimecodeToUs((bArr5[i8] & 255) | (bArr5[0] << 8));
            byte b4 = this.scratch.data[2];
            this.blockFlags = ((track.type == 2 || (i3 == ID_SIMPLE_BLOCK && (b4 & 128) == 128)) ? 1 : 0) | ((b4 & 8) == 8 ? Integer.MIN_VALUE : 0);
            this.blockState = 2;
            this.blockLacingSampleIndex = 0;
        }
        if (i3 != ID_SIMPLE_BLOCK) {
            writeSampleData(extractorInput, track, this.blockLacingSampleSizes[0]);
            return;
        }
        while (true) {
            int i26 = this.blockLacingSampleIndex;
            if (i26 >= this.blockLacingSampleCount) {
                this.blockState = 0;
                return;
            } else {
                writeSampleData(extractorInput, track, this.blockLacingSampleSizes[i26]);
                commitSampleToOutput(track, this.blockTimeUs + ((long) ((this.blockLacingSampleIndex * track.defaultSampleDurationNs) / 1000)));
                this.blockLacingSampleIndex++;
            }
        }
    }

    final void endMasterElement(int i3) throws ParserException {
        if (i3 == ID_BLOCK_GROUP) {
            if (this.blockState != 2) {
                return;
            }
            if (!this.sampleSeenReferenceBlock) {
                this.blockFlags |= 1;
            }
            commitSampleToOutput(this.tracks.get(this.blockTrackNumber), this.blockTimeUs);
            this.blockState = 0;
            return;
        }
        if (i3 == ID_TRACK_ENTRY) {
            if (isCodecSupported(this.currentTrack.codecId)) {
                Track track = this.currentTrack;
                track.initializeOutput(this.extractorOutput, track.number);
                SparseArray<Track> sparseArray = this.tracks;
                Track track2 = this.currentTrack;
                sparseArray.put(track2.number, track2);
            }
            this.currentTrack = null;
            return;
        }
        if (i3 == ID_SEEK) {
            int i4 = this.seekEntryId;
            if (i4 != -1) {
                long j3 = this.seekEntryPosition;
                if (j3 != -1) {
                    if (i4 == ID_CUES) {
                        this.cuesContentPosition = j3;
                        return;
                    }
                    return;
                }
            }
            throw new ParserException("Mandatory element SeekID or SeekPosition not found");
        }
        if (i3 == ID_CONTENT_ENCODING) {
            Track track3 = this.currentTrack;
            if (track3.hasContentEncryption) {
                if (track3.cryptoData == null) {
                    throw new ParserException("Encrypted Track found but ContentEncKeyID was not found");
                }
                track3.drmInitData = new DrmInitData(new DrmInitData.SchemeData(C16907C.UUID_NIL, "video/webm", this.currentTrack.cryptoData.encryptionKey));
                return;
            }
            return;
        }
        if (i3 == ID_CONTENT_ENCODINGS) {
            Track track4 = this.currentTrack;
            if (track4.hasContentEncryption && track4.sampleStrippedBytes != null) {
                throw new ParserException("Combining encryption and compression is not supported");
            }
            return;
        }
        if (i3 == 357149030) {
            if (this.timecodeScale == C16907C.TIME_UNSET) {
                this.timecodeScale = 1000000L;
            }
            long j4 = this.durationTimecode;
            if (j4 != C16907C.TIME_UNSET) {
                this.durationUs = scaleTimecodeToUs(j4);
                return;
            }
            return;
        }
        if (i3 == ID_TRACKS) {
            if (this.tracks.size() == 0) {
                throw new ParserException("No valid tracks were found");
            }
            this.extractorOutput.endTracks();
        } else if (i3 == ID_CUES && !this.sentSeekMap) {
            this.extractorOutput.seekMap(buildSeekMap());
            this.sentSeekMap = true;
        }
    }

    final void floatElement(int i3, double d3) {
        if (i3 == ID_SAMPLING_FREQUENCY) {
            this.currentTrack.sampleRate = (int) d3;
        }
        if (i3 == ID_DURATION) {
            this.durationTimecode = (long) d3;
            return;
        }
        switch (i3) {
            case ID_PRIMARY_R_CHROMATICITY_X /* 21969 */:
                this.currentTrack.primaryRChromaticityX = (float) d3;
                break;
            case ID_PRIMARY_R_CHROMATICITY_Y /* 21970 */:
                this.currentTrack.primaryRChromaticityY = (float) d3;
                break;
            case ID_PRIMARY_G_CHROMATICITY_X /* 21971 */:
                this.currentTrack.primaryGChromaticityX = (float) d3;
                break;
            case ID_PRIMARY_G_CHROMATICITY_Y /* 21972 */:
                this.currentTrack.primaryGChromaticityY = (float) d3;
                break;
            case ID_PRIMARY_B_CHROMATICITY_X /* 21973 */:
                this.currentTrack.primaryBChromaticityX = (float) d3;
                break;
            case ID_PRIMARY_B_CHROMATICITY_Y /* 21974 */:
                this.currentTrack.primaryBChromaticityY = (float) d3;
                break;
            case ID_WHITE_POINT_CHROMATICITY_X /* 21975 */:
                this.currentTrack.whitePointChromaticityX = (float) d3;
                break;
            case ID_WHITE_POINT_CHROMATICITY_Y /* 21976 */:
                this.currentTrack.whitePointChromaticityY = (float) d3;
                break;
            case ID_LUMNINANCE_MAX /* 21977 */:
                this.currentTrack.maxMasteringLuminance = (float) d3;
                break;
            case ID_LUMNINANCE_MIN /* 21978 */:
                this.currentTrack.minMasteringLuminance = (float) d3;
                break;
        }
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor
    public final void init(ExtractorOutput extractorOutput) {
        this.extractorOutput = extractorOutput;
    }

    final void integerElement(int i3, long j3) throws ParserException {
        if (i3 == ID_CONTENT_ENCODING_ORDER) {
            if (j3 == 0) {
                return;
            }
            throw new ParserException("ContentEncodingOrder " + j3 + " not supported");
        }
        if (i3 == ID_CONTENT_ENCODING_SCOPE) {
            if (j3 == 1) {
                return;
            }
            throw new ParserException("ContentEncodingScope " + j3 + " not supported");
        }
        switch (i3) {
            case ID_TRACK_TYPE /* 131 */:
                this.currentTrack.type = (int) j3;
                return;
            case ID_FLAG_DEFAULT /* 136 */:
                this.currentTrack.flagDefault = j3 == 1;
                return;
            case ID_BLOCK_DURATION /* 155 */:
                this.blockDurationUs = scaleTimecodeToUs(j3);
                return;
            case ID_CHANNELS /* 159 */:
                this.currentTrack.channelCount = (int) j3;
                return;
            case ID_PIXEL_WIDTH /* 176 */:
                this.currentTrack.width = (int) j3;
                return;
            case ID_CUE_TIME /* 179 */:
                this.cueTimesUs.add(scaleTimecodeToUs(j3));
                return;
            case ID_PIXEL_HEIGHT /* 186 */:
                this.currentTrack.height = (int) j3;
                return;
            case ID_TRACK_NUMBER /* 215 */:
                this.currentTrack.number = (int) j3;
                return;
            case ID_TIME_CODE /* 231 */:
                this.clusterTimecodeUs = scaleTimecodeToUs(j3);
                return;
            case ID_CUE_CLUSTER_POSITION /* 241 */:
                if (this.seenClusterPositionForCurrentCuePoint) {
                    return;
                }
                this.cueClusterPositions.add(j3);
                this.seenClusterPositionForCurrentCuePoint = true;
                return;
            case ID_REFERENCE_BLOCK /* 251 */:
                this.sampleSeenReferenceBlock = true;
                return;
            case ID_CONTENT_COMPRESSION_ALGORITHM /* 16980 */:
                if (j3 == 3) {
                    return;
                }
                throw new ParserException("ContentCompAlgo " + j3 + " not supported");
            case ID_DOC_TYPE_READ_VERSION /* 17029 */:
                if (j3 < 1 || j3 > 2) {
                    throw new ParserException("DocTypeReadVersion " + j3 + " not supported");
                }
                return;
            case ID_EBML_READ_VERSION /* 17143 */:
                if (j3 == 1) {
                    return;
                }
                throw new ParserException("EBMLReadVersion " + j3 + " not supported");
            case ID_CONTENT_ENCRYPTION_ALGORITHM /* 18401 */:
                if (j3 == 5) {
                    return;
                }
                throw new ParserException("ContentEncAlgo " + j3 + " not supported");
            case ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE /* 18408 */:
                if (j3 == 1) {
                    return;
                }
                throw new ParserException("AESSettingsCipherMode " + j3 + " not supported");
            case ID_SEEK_POSITION /* 21420 */:
                this.seekEntryPosition = j3 + this.segmentContentPosition;
                return;
            case ID_STEREO_MODE /* 21432 */:
                int i4 = (int) j3;
                if (i4 == 0) {
                    this.currentTrack.stereoMode = 0;
                    return;
                }
                if (i4 == 1) {
                    this.currentTrack.stereoMode = 2;
                    return;
                } else if (i4 == 3) {
                    this.currentTrack.stereoMode = 1;
                    return;
                } else {
                    if (i4 != 15) {
                        return;
                    }
                    this.currentTrack.stereoMode = 3;
                    return;
                }
            case ID_DISPLAY_WIDTH /* 21680 */:
                this.currentTrack.displayWidth = (int) j3;
                return;
            case ID_DISPLAY_UNIT /* 21682 */:
                this.currentTrack.displayUnit = (int) j3;
                return;
            case ID_DISPLAY_HEIGHT /* 21690 */:
                this.currentTrack.displayHeight = (int) j3;
                return;
            case ID_FLAG_FORCED /* 21930 */:
                this.currentTrack.flagForced = j3 == 1;
                return;
            case ID_CODEC_DELAY /* 22186 */:
                this.currentTrack.codecDelayNs = j3;
                return;
            case ID_SEEK_PRE_ROLL /* 22203 */:
                this.currentTrack.seekPreRollNs = j3;
                return;
            case ID_AUDIO_BIT_DEPTH /* 25188 */:
                this.currentTrack.audioBitDepth = (int) j3;
                return;
            case ID_DEFAULT_DURATION /* 2352003 */:
                this.currentTrack.defaultSampleDurationNs = (int) j3;
                return;
            case ID_TIMECODE_SCALE /* 2807729 */:
                this.timecodeScale = j3;
                return;
            default:
                switch (i3) {
                    case ID_COLOUR_RANGE /* 21945 */:
                        int i5 = (int) j3;
                        if (i5 == 1) {
                            this.currentTrack.colorRange = 2;
                            return;
                        } else {
                            if (i5 != 2) {
                                return;
                            }
                            this.currentTrack.colorRange = 1;
                            return;
                        }
                    case ID_COLOUR_TRANSFER /* 21946 */:
                        int i6 = (int) j3;
                        if (i6 != 1) {
                            if (i6 == 16) {
                                this.currentTrack.colorTransfer = 6;
                                return;
                            } else if (i6 == 18) {
                                this.currentTrack.colorTransfer = 7;
                                return;
                            } else if (i6 != 6 && i6 != 7) {
                                return;
                            }
                        }
                        this.currentTrack.colorTransfer = 3;
                        return;
                    case ID_COLOUR_PRIMARIES /* 21947 */:
                        Track track = this.currentTrack;
                        track.hasColorInfo = true;
                        int i7 = (int) j3;
                        if (i7 == 1) {
                            track.colorSpace = 1;
                            return;
                        }
                        if (i7 == 9) {
                            track.colorSpace = 6;
                            return;
                        } else {
                            if (i7 == 4 || i7 == 5 || i7 == 6 || i7 == 7) {
                                track.colorSpace = 2;
                                return;
                            }
                            return;
                        }
                    case ID_MAX_CLL /* 21948 */:
                        this.currentTrack.maxContentLuminance = (int) j3;
                        return;
                    case ID_MAX_FALL /* 21949 */:
                        this.currentTrack.maxFrameAverageLuminance = (int) j3;
                        return;
                    default:
                        return;
                }
        }
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor
    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws InterruptedException, IOException {
        this.sampleRead = false;
        boolean z2 = true;
        while (z2 && !this.sampleRead) {
            z2 = this.reader.read(extractorInput);
            if (z2 && maybeSeekForCues(positionHolder, extractorInput.getPosition())) {
                return 1;
            }
        }
        if (z2) {
            return 0;
        }
        for (int i3 = 0; i3 < this.tracks.size(); i3++) {
            this.tracks.valueAt(i3).outputPendingSampleMetadata();
        }
        return -1;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor
    public final void release() {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor
    public final void seek(long j3, long j4) {
        this.clusterTimecodeUs = C16907C.TIME_UNSET;
        this.blockState = 0;
        this.reader.reset();
        this.varintReader.reset();
        resetSample();
        for (int i3 = 0; i3 < this.tracks.size(); i3++) {
            this.tracks.valueAt(i3).reset();
        }
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor
    public final boolean sniff(ExtractorInput extractorInput) throws InterruptedException, IOException {
        return new Sniffer().sniff(extractorInput);
    }

    final void startMasterElement(int i3, long j3, long j4) throws ParserException {
        if (i3 == ID_BLOCK_GROUP) {
            this.sampleSeenReferenceBlock = false;
            return;
        }
        if (i3 == ID_TRACK_ENTRY) {
            this.currentTrack = new Track();
            return;
        }
        if (i3 == ID_CUE_POINT) {
            this.seenClusterPositionForCurrentCuePoint = false;
            return;
        }
        if (i3 == ID_SEEK) {
            this.seekEntryId = -1;
            this.seekEntryPosition = -1L;
            return;
        }
        if (i3 == ID_CONTENT_ENCRYPTION) {
            this.currentTrack.hasContentEncryption = true;
            return;
        }
        if (i3 == ID_MASTERING_METADATA) {
            this.currentTrack.hasColorInfo = true;
            return;
        }
        if (i3 == ID_SEGMENT) {
            long j5 = this.segmentContentPosition;
            if (j5 != -1 && j5 != j3) {
                throw new ParserException("Multiple Segment elements not supported");
            }
            this.segmentContentPosition = j3;
            this.segmentContentSize = j4;
            return;
        }
        if (i3 == ID_CUES) {
            this.cueTimesUs = new LongArray();
            this.cueClusterPositions = new LongArray();
        } else if (i3 == ID_CLUSTER && !this.sentSeekMap) {
            if (this.seekForCuesEnabled && this.cuesContentPosition != -1) {
                this.seekForCues = true;
            } else {
                this.extractorOutput.seekMap(new SeekMap.Unseekable(this.durationUs));
                this.sentSeekMap = true;
            }
        }
    }

    final void stringElement(int i3, String str) throws ParserException {
        if (i3 == 134) {
            this.currentTrack.codecId = str;
            return;
        }
        if (i3 != ID_DOC_TYPE) {
            if (i3 != ID_LANGUAGE) {
                return;
            }
            this.currentTrack.language = str;
        } else {
            if (DOC_TYPE_WEBM.equals(str) || DOC_TYPE_MATROSKA.equals(str)) {
                return;
            }
            throw new ParserException("DocType " + str + " not supported");
        }
    }
}
