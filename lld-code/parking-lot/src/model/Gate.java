package model;

import enums.GateType;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public abstract class Gate {
    protected final String id;

    protected abstract GateType getType();
}
