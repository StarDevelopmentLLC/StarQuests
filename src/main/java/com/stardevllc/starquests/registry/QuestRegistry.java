package com.stardevllc.starquests.registry;

import com.stardevllc.registry.HashRegistry;
import com.stardevllc.registry.result.RegisterResult;
import com.stardevllc.starlib.injector.FieldInjector;
import com.stardevllc.starlib.objects.key.Keys;
import com.stardevllc.starquests.holder.QuestHolder;
import com.stardevllc.starquests.quests.Quest;

import java.util.ArrayList;
import java.util.List;

public class QuestRegistry extends HashRegistry<Quest<?>> {
    
    private final FieldInjector injector;
    
    public QuestRegistry(FieldInjector injector) {
        super(Keys.of("quests"), "Quests");
        this.injector = injector;
    }
    
    public <H extends QuestHolder<?>> List<Quest<H>> getObjects(Class<H> holderType) {
        List<Quest<H>> quests = new ArrayList<>();
        for (Quest<?> quest : this.values()) {
            if (quest.getHolderType().isAssignableFrom(holderType)) {
                quests.add((Quest<H>) quest);
            }
        }
        
        return quests;
    }
    
    @Override
    public RegisterResult<Quest<?>> register(String key, Quest<?> object) {
        return super.register(key, injector.inject(object));
    }
    
    public RegisterResult<Quest<?>> register(Quest<?> quest) {
        return register(quest.getId(), quest);
    }
    
    public <H extends QuestHolder<?>> Quest<H> register(Quest.Builder<H> builder) {
        Quest<H> quest = builder.build();
        register(quest);
        return quest;
    }
}
