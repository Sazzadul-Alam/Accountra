import {AggregatedRole} from './AggregatedRole';

export class Role {
    checked: boolean;
    roleId?: number;
    roleName?: string;
    createdBy?: string;
    dateCreated?: string;
    dateLastUpdated?: string;
    aggregatedRole?: AggregatedRole;
    taskParam?: string;

    constructor() {
        this.checked = false; // Initialize with a default value
    }
}

