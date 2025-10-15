class Filter {
    name?:string
    key?:string
    type?:string
    suffix?:[
        {
            date:[{name:'Is'},{name:'Is Not'},{name:'Is Before'},{name:'Is After'},{name:'Is on or before'},{name:'Is on or after'}],
            other:[{name:'Is'},{name:'Is Not'}]
        }
    ]
    prefix?:[{name:'And'},{name:'Or'}]
    values?:[]
}
class selectedFilter {
    prefix?:string
    key?:string
    suffix?:string
    value?:string
}
export interface FilterData {
    filters:Filter[]
    selectedFilters:selectedFilter[]
}

