package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.common.base.Splitter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
final class SefReader {

    /* JADX INFO: renamed from: d */
    private static final Splitter f75797d = Splitter.m79335f(':');

    /* JADX INFO: renamed from: e */
    private static final Splitter f75798e = Splitter.m79335f('*');

    /* JADX INFO: renamed from: a */
    private final List f75799a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private int f75800b = 0;

    /* JADX INFO: renamed from: c */
    private int f75801c;

    /* JADX INFO: loaded from: classes11.dex */
    private static final class DataReference {

        /* JADX INFO: renamed from: a */
        public final int f75802a;

        /* JADX INFO: renamed from: b */
        public final long f75803b;

        /* JADX INFO: renamed from: c */
        public final int f75804c;

        public DataReference(int i3, long j3, int i4) {
            this.f75802a = i3;
            this.f75803b = j3;
            this.f75804c = i4;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m69754a(ExtractorInput extractorInput, PositionHolder positionHolder) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(8);
        extractorInput.readFully(parsableByteArray.m73858e(), 0, 8);
        this.f75801c = parsableByteArray.m73872u() + 8;
        if (parsableByteArray.m73868q() != 1397048916) {
            positionHolder.f75315a = 0L;
        } else {
            positionHolder.f75315a = extractorInput.getPosition() - ((long) (this.f75801c - 12));
            this.f75800b = 2;
        }
    }

    /* JADX INFO: renamed from: b */
    private static int m69755b(String str) throws ParserException {
        str.hashCode();
        switch (str) {
            case "SlowMotion_Data":
                return 2192;
            case "Super_SlowMotion_Edit_Data":
                return 2819;
            case "Super_SlowMotion_Data":
                return 2816;
            case "Super_SlowMotion_Deflickering_On":
                return 2820;
            case "Super_SlowMotion_BGM":
                return 2817;
            default:
                throw ParserException.m67974a("Invalid SEF name", null);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m69756d(ExtractorInput extractorInput, PositionHolder positionHolder) {
        long length = extractorInput.getLength();
        int i3 = this.f75801c - 20;
        ParsableByteArray parsableByteArray = new ParsableByteArray(i3);
        extractorInput.readFully(parsableByteArray.m73858e(), 0, i3);
        for (int i4 = 0; i4 < i3 / 12; i4++) {
            parsableByteArray.m73854V(2);
            short sM73874w = parsableByteArray.m73874w();
            if (sM73874w == 2192 || sM73874w == 2816 || sM73874w == 2817 || sM73874w == 2819 || sM73874w == 2820) {
                this.f75799a.add(new DataReference(sM73874w, (length - ((long) this.f75801c)) - ((long) parsableByteArray.m73872u()), parsableByteArray.m73872u()));
            } else {
                parsableByteArray.m73854V(8);
            }
        }
        if (this.f75799a.isEmpty()) {
            positionHolder.f75315a = 0L;
        } else {
            this.f75800b = 3;
            positionHolder.f75315a = ((DataReference) this.f75799a.get(0)).f75803b;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m69757e(ExtractorInput extractorInput, List list) throws ParserException {
        long position = extractorInput.getPosition();
        int length = (int) ((extractorInput.getLength() - extractorInput.getPosition()) - ((long) this.f75801c));
        ParsableByteArray parsableByteArray = new ParsableByteArray(length);
        extractorInput.readFully(parsableByteArray.m73858e(), 0, length);
        for (int i3 = 0; i3 < this.f75799a.size(); i3++) {
            DataReference dataReference = (DataReference) this.f75799a.get(i3);
            parsableByteArray.m73853U((int) (dataReference.f75803b - position));
            parsableByteArray.m73854V(4);
            int iM73872u = parsableByteArray.m73872u();
            int iM69755b = m69755b(parsableByteArray.m73837E(iM73872u));
            int i4 = dataReference.f75804c - (iM73872u + 8);
            if (iM69755b == 2192) {
                list.add(m69758f(parsableByteArray, i4));
            } else if (iM69755b != 2816 && iM69755b != 2817 && iM69755b != 2819 && iM69755b != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private static SlowMotionData m69758f(ParsableByteArray parsableByteArray, int i3) throws ParserException {
        ArrayList arrayList = new ArrayList();
        List listM79342k = f75798e.m79342k(parsableByteArray.m73837E(i3));
        for (int i4 = 0; i4 < listM79342k.size(); i4++) {
            List listM79342k2 = f75797d.m79342k((CharSequence) listM79342k.get(i4));
            if (listM79342k2.size() != 3) {
                throw ParserException.m67974a(null, null);
            }
            try {
                arrayList.add(new SlowMotionData.Segment(Long.parseLong((String) listM79342k2.get(0)), Long.parseLong((String) listM79342k2.get(1)), 1 << (Integer.parseInt((String) listM79342k2.get(2)) - 1)));
            } catch (NumberFormatException e3) {
                throw ParserException.m67974a(null, e3);
            }
        }
        return new SlowMotionData(arrayList);
    }

    /* JADX INFO: renamed from: c */
    public int m69759c(ExtractorInput extractorInput, PositionHolder positionHolder, List list) throws ParserException {
        int i3 = this.f75800b;
        long j3 = 0;
        if (i3 == 0) {
            long length = extractorInput.getLength();
            if (length != -1 && length >= 8) {
                j3 = length - 8;
            }
            positionHolder.f75315a = j3;
            this.f75800b = 1;
        } else if (i3 == 1) {
            m69754a(extractorInput, positionHolder);
        } else if (i3 == 2) {
            m69756d(extractorInput, positionHolder);
        } else {
            if (i3 != 3) {
                throw new IllegalStateException();
            }
            m69757e(extractorInput, list);
            positionHolder.f75315a = 0L;
        }
        return 1;
    }

    /* JADX INFO: renamed from: g */
    public void m69760g() {
        this.f75799a.clear();
        this.f75800b = 0;
    }
}
