<template>

    <v-card outlined>
        <v-card-title>
            ChangeMenuItemPrice
        </v-card-title>

        <v-card-text>
            <Number label="RestaurantId" v-model="value.restaurantId" :editMode="editMode"/>
            <Number label="MenuId" v-model="value.menuId" :editMode="editMode"/>
            <Number label="Price" v-model="value.price" :editMode="editMode"/>
        </v-card-text>

        <v-card-actions>
            <v-spacer></v-spacer>
            <v-btn
                    color="deep-purple lighten-2"
                    text
                    @click="changeMenuItemPrice"
            >
                ChangeMenuItemPrice
            </v-btn>
            
            <v-btn
                    color="deep-purple lighten-2"
                    text
                    @click="close"
            >
                Close
            </v-btn>
        </v-card-actions>
    </v-card>

</template>

<script>

export default {
    name: 'ChangeMenuItemPriceCommand',
    components:{
    },
    props: {},
    data: () => ({
        editMode: true,
        value: {},
    }),
    created() {
        this.value.restaurantId = 0;
        this.value.menuId = 0;
        this.value.price = 0;
    },
    watch: {
    },
    methods: {
        changeMenuItemPrice() {
            this.$emit('changeMenuItemPrice', this.value);
        },
        close() {
            this.$emit('closeDialog');
        },
        change() {
            this.$emit("update:modelValue", this.value);
        },
    }
}
</script>

