<template>
    <div>
        <Number
            label="UserId"
            v-model="value.userId"
            :editMode="editMode"
        />
        <String
            label="Role"
            v-model="value.role"
            :editMode="editMode"
        />
        <Date
            label="CreatedAt"
            v-model="value.createdAt"
            :editMode="editMode"
        />
        <Date
            label="UpdatedAt"
            v-model="value.updatedAt"
            :editMode="editMode"
        />
        <Date
            label="DeletedAt"
            v-model="value.deletedAt"
            :editMode="editMode"
        />
        <Number
            label="AdminId"
            v-model="value.adminId"
            :editMode="editMode"
        />
        <Date
            label="StatusChangedAt"
            v-model="value.statusChangedAt"
            :editMode="editMode"
        />
        <Date
            label="ChangedByAdminAt"
            v-model="value.changedByAdminAt"
            :editMode="editMode"
        />
        <String
            label="Status"
            v-model="value.status"
            :editMode="editMode"
        />
        <UserType
            offline
            label="UserType"
            v-model="value.userType"
            :editMode="editMode"
            @change="change"
        />
        <PersonalInfo
            offline
            label="PersonalInfo"
            v-model="value.personalInfo"
            :editMode="editMode"
            @change="change"
        />
        <UserAdminStatus
            offline
            label="AdminStatus"
            v-model="value.adminStatus"
            :editMode="editMode"
            @change="change"
        />
        <DeliveryRider
            offline
            label="DeliveryRider"
            v-model="value.deliveryRider"
            :editMode="editMode"
            @change="change"
        />
        <v-row class="ma-0 pa-0">
            <v-spacer></v-spacer>
            <v-btn width="64px" color="primary" @click="save">
                저장
            </v-btn>
        </v-row>
    </div>
</template>


<script>
import BaseEntity from './base-ui/BaseEntity.vue'

export default {
    name: 'User',
    mixins:[BaseEntity],
    components:{
    },
    
    data: () => ({
        path: "users",
        value: {
        }
    }),
    created(){
    },
    computed:{
    },
    methods: {
    },
}
</script>
