package com.google.type;

import com.google.protobuf.Internal;

/* JADX INFO: loaded from: classes14.dex */
public enum CalendarPeriod implements Internal.EnumLite {
    CALENDAR_PERIOD_UNSPECIFIED(0),
    DAY(1),
    WEEK(2),
    FORTNIGHT(3),
    MONTH(4),
    QUARTER(5),
    HALF(6),
    YEAR(7),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: m */
    private static final Internal.EnumLiteMap f94089m = new Internal.EnumLiteMap<CalendarPeriod>() { // from class: com.google.type.CalendarPeriod.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CalendarPeriod findValueByNumber(int i3) {
            return CalendarPeriod.m88899a(i3);
        }
    };

    /* JADX INFO: renamed from: b */
    private final int f94091b;

    /* JADX INFO: loaded from: classes9.dex */
    private static final class CalendarPeriodVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a */
        static final Internal.EnumVerifier f94092a = new CalendarPeriodVerifier();

        private CalendarPeriodVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i3) {
            return CalendarPeriod.m88899a(i3) != null;
        }
    }

    CalendarPeriod(int i3) {
        this.f94091b = i3;
    }

    /* JADX INFO: renamed from: a */
    public static CalendarPeriod m88899a(int i3) {
        switch (i3) {
            case 0:
                return CALENDAR_PERIOD_UNSPECIFIED;
            case 1:
                return DAY;
            case 2:
                return WEEK;
            case 3:
                return FORTNIGHT;
            case 4:
                return MONTH;
            case 5:
                return QUARTER;
            case 6:
                return HALF;
            case 7:
                return YEAR;
            default:
                return null;
        }
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f94091b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
