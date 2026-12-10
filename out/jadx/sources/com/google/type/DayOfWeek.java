package com.google.type;

import com.google.protobuf.Internal;

/* JADX INFO: loaded from: classes5.dex */
public enum DayOfWeek implements Internal.EnumLite {
    DAY_OF_WEEK_UNSPECIFIED(0),
    MONDAY(1),
    TUESDAY(2),
    WEDNESDAY(3),
    THURSDAY(4),
    FRIDAY(5),
    SATURDAY(6),
    SUNDAY(7),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: m */
    private static final Internal.EnumLiteMap f94110m = new Internal.EnumLiteMap<DayOfWeek>() { // from class: com.google.type.DayOfWeek.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DayOfWeek findValueByNumber(int i3) {
            return DayOfWeek.m88904a(i3);
        }
    };

    /* JADX INFO: renamed from: b */
    private final int f94112b;

    /* JADX INFO: loaded from: classes8.dex */
    private static final class DayOfWeekVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a */
        static final Internal.EnumVerifier f94113a = new DayOfWeekVerifier();

        private DayOfWeekVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i3) {
            return DayOfWeek.m88904a(i3) != null;
        }
    }

    DayOfWeek(int i3) {
        this.f94112b = i3;
    }

    /* JADX INFO: renamed from: a */
    public static DayOfWeek m88904a(int i3) {
        switch (i3) {
            case 0:
                return DAY_OF_WEEK_UNSPECIFIED;
            case 1:
                return MONDAY;
            case 2:
                return TUESDAY;
            case 3:
                return WEDNESDAY;
            case 4:
                return THURSDAY;
            case 5:
                return FRIDAY;
            case 6:
                return SATURDAY;
            case 7:
                return SUNDAY;
            default:
                return null;
        }
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f94112b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
