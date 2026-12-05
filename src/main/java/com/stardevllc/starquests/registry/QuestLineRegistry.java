package com.stardevllc.starquests.registry;

import com.stardevllc.registry.HashRegistry;
import com.stardevllc.registry.result.RegisterResult;
import com.stardevllc.starlib.injector.FieldInjector;
import com.stardevllc.starlib.objects.key.Keys;
import com.stardevllc.starquests.holder.QuestHolder;
import com.stardevllc.starquests.line.QuestLine;

import java.util.ArrayList;
import java.util.List;

public class QuestLineRegistry extends HashRegistry<QuestLine<?>> {
    
    private final FieldInjector injector;
    
    public QuestLineRegistry(FieldInjector injector) {
        super(Keys.of("questlines"), "Quest Lines");
        this.injector = injector;
    }
    
    public <H extends QuestHolder<?>> List<QuestLine<H>> getObjects(Class<H> holderType) {
        List<QuestLine<H>> quests = new ArrayList<>();
        for (QuestLine<?> questLine : this.values()) {
            if (questLine.getHolderType().isAssignableFrom(holderType)) {
                quests.add((QuestLine<H>) questLine);
            }
        }
        
        return quests;
    }
    
    @Override
    public RegisterResult<QuestLine<?>> register(String key, QuestLine<?> object) {
        return super.register(key, injector.inject(object));
    }
    
    public RegisterResult<QuestLine<?>> register(QuestLine<?> object) {
        return register(object.getId(), object);
    }
    
    public <H extends QuestHolder<?>> QuestLine<H> register(QuestLine.Builder<H> builder) {
        QuestLine<H> questLine = builder.build();
        register(questLine);
        return questLine;
    }
}
