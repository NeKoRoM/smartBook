package org.threeten.p424bp;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.regex.Pattern;
import org.threeten.p424bp.jdk8.Jdk8Methods;
import org.threeten.p424bp.zone.ZoneRules;
import org.threeten.p424bp.zone.ZoneRulesException;
import org.threeten.p424bp.zone.ZoneRulesProvider;

/* JADX INFO: loaded from: classes10.dex */
final class ZoneRegion extends ZoneId implements Serializable {
    private static final Pattern PATTERN = Pattern.compile("[A-Za-z][A-Za-z0-9~/._+-]+");
    private static final long serialVersionUID = 8386373296231747096L;

    /* JADX INFO: renamed from: id */
    private final String f187576id;
    private final transient ZoneRules rules;

    ZoneRegion(String str, ZoneRules zoneRules) {
        this.f187576id = str;
        this.rules = zoneRules;
    }

    static ZoneRegion ofId(String str, boolean z2) {
        ZoneRules rules;
        Jdk8Methods.requireNonNull(str, "zoneId");
        if (str.length() < 2 || !PATTERN.matcher(str).matches()) {
            throw new DateTimeException("Invalid ID for region-based ZoneId, invalid format: " + str);
        }
        try {
            rules = ZoneRulesProvider.getRules(str, true);
        } catch (ZoneRulesException e3) {
            if (str.equals("GMT0")) {
                rules = ZoneOffset.UTC.getRules();
            } else {
                if (z2) {
                    throw e3;
                }
                rules = null;
            }
        }
        return new ZoneRegion(str, rules);
    }

    private static ZoneRegion ofLenient(String str) {
        if (str.equals("Z") || str.startsWith("+") || str.startsWith("-")) {
            throw new DateTimeException("Invalid ID for region-based ZoneId, invalid format: " + str);
        }
        if (str.equals("UTC") || str.equals("GMT") || str.equals("UT")) {
            return new ZoneRegion(str, ZoneOffset.UTC.getRules());
        }
        if (str.startsWith("UTC+") || str.startsWith("GMT+") || str.startsWith("UTC-") || str.startsWith("GMT-")) {
            ZoneOffset zoneOffsetM165376of = ZoneOffset.m165376of(str.substring(3));
            if (zoneOffsetM165376of.getTotalSeconds() == 0) {
                return new ZoneRegion(str.substring(0, 3), zoneOffsetM165376of.getRules());
            }
            return new ZoneRegion(str.substring(0, 3) + zoneOffsetM165376of.getId(), zoneOffsetM165376of.getRules());
        }
        if (!str.startsWith("UT+") && !str.startsWith("UT-")) {
            return ofId(str, false);
        }
        ZoneOffset zoneOffsetM165376of2 = ZoneOffset.m165376of(str.substring(2));
        if (zoneOffsetM165376of2.getTotalSeconds() == 0) {
            return new ZoneRegion("UT", zoneOffsetM165376of2.getRules());
        }
        return new ZoneRegion("UT" + zoneOffsetM165376of2.getId(), zoneOffsetM165376of2.getRules());
    }

    static ZoneId readExternal(DataInput dataInput) throws IOException {
        return ofLenient(dataInput.readUTF());
    }

    private Object readResolve() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new Ser((byte) 7, this);
    }

    @Override // org.threeten.p424bp.ZoneId
    public String getId() {
        return this.f187576id;
    }

    @Override // org.threeten.p424bp.ZoneId
    public ZoneRules getRules() {
        ZoneRules zoneRules = this.rules;
        return zoneRules != null ? zoneRules : ZoneRulesProvider.getRules(this.f187576id, false);
    }

    @Override // org.threeten.p424bp.ZoneId
    void write(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(7);
        writeExternal(dataOutput);
    }

    void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeUTF(this.f187576id);
    }
}
