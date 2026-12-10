package com.dynatrace.android.agent;

import com.dynatrace.android.agent.conf.DataCollectionLevel;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'd' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes8.dex */
public final class EventType {

    /* JADX INFO: renamed from: d */
    public static final EventType f68497d;

    /* JADX INFO: renamed from: f */
    public static final EventType f68498f;

    /* JADX INFO: renamed from: g */
    public static final EventType f68499g;

    /* JADX INFO: renamed from: h */
    public static final EventType f68500h;

    /* JADX INFO: renamed from: i */
    public static final EventType f68501i;

    /* JADX INFO: renamed from: j */
    public static final EventType f68502j;

    /* JADX INFO: renamed from: k */
    public static final EventType f68503k;

    /* JADX INFO: renamed from: l */
    public static final EventType f68504l;

    /* JADX INFO: renamed from: m */
    public static final EventType f68505m;

    /* JADX INFO: renamed from: n */
    public static final EventType f68506n;

    /* JADX INFO: renamed from: o */
    public static final EventType f68507o;

    /* JADX INFO: renamed from: p */
    public static final EventType f68508p;

    /* JADX INFO: renamed from: q */
    public static final EventType f68509q;

    /* JADX INFO: renamed from: r */
    public static final EventType f68510r;

    /* JADX INFO: renamed from: s */
    public static final EventType f68511s;

    /* JADX INFO: renamed from: t */
    public static final EventType f68512t;

    /* JADX INFO: renamed from: u */
    public static final EventType f68513u;

    /* JADX INFO: renamed from: v */
    public static final EventType f68514v;

    /* JADX INFO: renamed from: w */
    public static final EventType f68515w;

    /* JADX INFO: renamed from: x */
    public static final EventType f68516x;

    /* JADX INFO: renamed from: y */
    private static final /* synthetic */ EventType[] f68517y;

    /* JADX INFO: renamed from: b */
    private int f68518b;

    /* JADX INFO: renamed from: c */
    private DataCollectionLevel f68519c;

    static {
        DataCollectionLevel dataCollectionLevel = DataCollectionLevel.PERFORMANCE;
        EventType eventType = new EventType("ACTION_MANUAL", 0, 1, dataCollectionLevel);
        f68497d = eventType;
        EventType eventType2 = new EventType("ACTION_AUTO", 1, 6, dataCollectionLevel);
        f68498f = eventType2;
        DataCollectionLevel dataCollectionLevel2 = DataCollectionLevel.OFF;
        EventType eventType3 = new EventType("ACTION_AUTO_LOADING_APP", 2, 6, dataCollectionLevel2);
        f68499g = eventType3;
        DataCollectionLevel dataCollectionLevel3 = DataCollectionLevel.USER_BEHAVIOR;
        EventType eventType4 = new EventType("NAMED_EVENT", 3, 10, dataCollectionLevel3);
        f68500h = eventType4;
        EventType eventType5 = new EventType("VALUE_STRING", 4, 11, dataCollectionLevel3);
        f68501i = eventType5;
        EventType eventType6 = new EventType("VALUE_INT64", 5, 12, dataCollectionLevel3);
        f68502j = eventType6;
        EventType eventType7 = new EventType("VALUE_DOUBLE", 6, 13, dataCollectionLevel3);
        f68503k = eventType7;
        EventType eventType8 = new EventType("VISIT_END", 7, 19, dataCollectionLevel);
        f68504l = eventType8;
        EventType eventType9 = new EventType("APP_START", 8, 20, dataCollectionLevel);
        f68505m = eventType9;
        EventType eventType10 = new EventType("DISPLAY", 9, 21, dataCollectionLevel);
        f68506n = eventType10;
        EventType eventType11 = new EventType("REDISPLAY", 10, 22, dataCollectionLevel);
        f68507o = eventType11;
        EventType eventType12 = new EventType("WEB_REQUEST", 11, 30, dataCollectionLevel);
        f68508p = eventType12;
        EventType eventType13 = new EventType("ERROR_INT", 12, 40, dataCollectionLevel);
        f68509q = eventType13;
        EventType eventType14 = new EventType("ERROR_EXCEPTION", 13, 42, dataCollectionLevel);
        f68510r = eventType14;
        EventType eventType15 = new EventType("CRASH", 14, 50, dataCollectionLevel2);
        f68511s = eventType15;
        EventType eventType16 = new EventType("IDENTIFY_USER", 15, 60, dataCollectionLevel3);
        f68512t = eventType16;
        EventType eventType17 = new EventType("SELF_MONITORING_EVENT", 16, 90, dataCollectionLevel);
        f68513u = eventType17;
        EventType eventType18 = new EventType("RAGE_TAP", 17, 97, dataCollectionLevel);
        f68514v = eventType18;
        EventType eventType19 = new EventType("EVENT_API", 18, 98, dataCollectionLevel);
        f68515w = eventType19;
        EventType eventType20 = new EventType("PLACEHOLDER", 19, -1, dataCollectionLevel3);
        f68516x = eventType20;
        f68517y = new EventType[]{eventType, eventType2, eventType3, eventType4, eventType5, eventType6, eventType7, eventType8, eventType9, eventType10, eventType11, eventType12, eventType13, eventType14, eventType15, eventType16, eventType17, eventType18, eventType19, eventType20};
    }

    private EventType(String str, int i3, int i4, DataCollectionLevel dataCollectionLevel) {
        super(str, i3);
        this.f68518b = i4;
        this.f68519c = dataCollectionLevel;
    }

    public static EventType valueOf(String str) {
        return (EventType) Enum.valueOf(EventType.class, str);
    }

    public static EventType[] values() {
        return (EventType[]) f68517y.clone();
    }

    /* JADX INFO: renamed from: a */
    public DataCollectionLevel m61048a() {
        return this.f68519c;
    }

    /* JADX INFO: renamed from: b */
    public int m61049b() {
        return this.f68518b;
    }
}
